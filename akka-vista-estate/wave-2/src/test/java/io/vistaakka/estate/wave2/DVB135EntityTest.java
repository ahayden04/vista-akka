package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DVB135EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDVB135() {
    var testKit = EventSourcedTestKit.of("va-east-135", DVB135Entity::new);

    var typed = new DVB135Entity.PrimaryRecord("1001", "va-east", "31", "VAL_NAME", "VAL_ABBREVIATION", 42.0, "VAL_SENSITIVECONDITIONPRINTNAME", 42.0, "VAL_LONGDESCRIPTION", Map.of("station", "500"));
    var r1 = testKit.method(DVB135Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DVB135Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DVB135Entity::recordRpcCall)
        .invoke(new DVB135Entity.RpcCommand("MPI GETCORRESPONDINGIDS", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DVB");
    assertThat(state.packageIen()).isEqualTo(135);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DVB135Entity.FILE_SCHEMAS.size()).isEqualTo(23);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-135", DVB135Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_ABBREVIATION^42.0^VAL_SENSITIVECONDITIONPRINTNAME");
    var r = testKit.method(DVB135Entity::ingestRawFileManNodes)
        .invoke(new DVB135Entity.RawFileManNodeCommand("31", "2002", "va-east", rawNodes));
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
    var testKit = EventSourcedTestKit.of("va-east-neg-135", DVB135Entity::new);
    var res = testKit.method(DVB135Entity::upsertRecord)
        .invoke(new DVB135Entity.RecordEntry("31", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
