package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ETS583EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForETS583() {
    var testKit = EventSourcedTestKit.of("va-east-583", ETS583Entity::new);

    var typed = new ETS583Entity.PrimaryRecord("1001", "va-east", "129.22", "VAL_RXCUI1", "VAL_RELATIONSHIPREL", "VAL_RXCUI2", "VAL_SECONDARYRELATIONSHIPRELA", "VAL_SOURCESAB", "VAL_SUPPRESSIONFLAGSUPPRESS", "VAL_CONTENTVIEWFLAGCVF", "VAL_UNIQUERECORDID", Map.of("station", "500"));
    var r1 = testKit.method(ETS583Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ETS583Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ETS583Entity::recordRpcCall)
        .invoke(new ETS583Entity.RpcCommand("ETS_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ETS");
    assertThat(state.packageIen()).isEqualTo(583);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ETS583Entity.FILE_SCHEMAS.size()).isEqualTo(10);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-583", ETS583Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_RXCUI1^VAL_RELATIONSHIPREL^VAL_RXCUI2^VAL_SECONDARYRELATIONSHIPRELA^VAL_SOURCESAB^VAL_SUPPRESSIONFLAGSUPPRESS^VAL_CONTENTVIEWFLAGCVF");
    var r = testKit.method(ETS583Entity::ingestRawFileManNodes)
        .invoke(new ETS583Entity.RawFileManNodeCommand("129.22", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.rxcui1()).isEqualTo("VAL_RXCUI1");
    assertThat(parsed.relationshipRel()).isEqualTo("VAL_RELATIONSHIPREL");
    assertThat(parsed.rxcui2()).isEqualTo("VAL_RXCUI2");
    assertThat(parsed.secondaryRelationshipRela()).isEqualTo("VAL_SECONDARYRELATIONSHIPRELA");
    assertThat(parsed.sourceSab()).isEqualTo("VAL_SOURCESAB");
    assertThat(parsed.suppressionFlagSuppress()).isEqualTo("VAL_SUPPRESSIONFLAGSUPPRESS");
    assertThat(parsed.contentViewFlagCvf()).isEqualTo("VAL_CONTENTVIEWFLAGCVF");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-583", ETS583Entity::new);
    var res = testKit.method(ETS583Entity::upsertRecord)
        .invoke(new ETS583Entity.RecordEntry("129.22", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
