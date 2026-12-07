package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DVBA173EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDVBA173() {
    var testKit = EventSourcedTestKit.of("va-east-173", DVBA173Entity::new);

    var typed = new DVBA173Entity.PrimaryRecord("1001", "va-east", "31", "VAL_NAME", "VAL_ABBREVIATION", 42.0, "VAL_SENSITIVECONDITIONPRINTNAME", 42.0, "VAL_LONGDESCRIPTION", Map.of("station", "500"));
    var r1 = testKit.method(DVBA173Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DVBA173Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DVBA173Entity::recordRpcCall)
        .invoke(new DVBA173Entity.RpcCommand("DVBAB GET SET", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DVBA");
    assertThat(state.packageIen()).isEqualTo(173);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DVBA173Entity.FILE_SCHEMAS.size()).isEqualTo(11);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-173", DVBA173Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_ABBREVIATION^42.0^VAL_SENSITIVECONDITIONPRINTNAME");
    var r = testKit.method(DVBA173Entity::ingestRawFileManNodes)
        .invoke(new DVBA173Entity.RawFileManNodeCommand("31", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.abbreviation()).isEqualTo("VAL_ABBREVIATION");
    assertThat(parsed.dxCode()).isEqualTo(42.0);
    assertThat(parsed.sensitiveConditionPrintName()).isEqualTo("VAL_SENSITIVECONDITIONPRINTNAME");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-173", DVBA173Entity::new);
    var res = testKit.method(DVBA173Entity::upsertRecord)
        .invoke(new DVBA173Entity.RecordEntry("31", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
