package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GMRC294EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForGMRC294() {
    var testKit = EventSourcedTestKit.of("va-east-294", GMRC294Entity::new);

    var typed = new GMRC294Entity.PrimaryRecord("1001", "va-east", "123", "3261204", "101", "101", "101", "101", "101", "3261204", "101", "101", "101", "101", "101", "101", "101", "101", "1", "C", "I", Map.of("station", "500"));
    var r1 = testKit.method(GMRC294Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(GMRC294Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(GMRC294Entity::recordRpcCall)
        .invoke(new GMRC294Entity.RpcCommand("GMRC LIST CONSULT REQUESTS", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("GMRC");
    assertThat(state.packageIen()).isEqualTo(294);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(GMRC294Entity.FILE_SCHEMAS.size()).isEqualTo(3);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-294", GMRC294Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^101^101^101^101^101^3261204^101^101^101^101^101^101^101^101^1^C^I");
    var r = testKit.method(GMRC294Entity::ingestRawFileManNodes)
        .invoke(new GMRC294Entity.RawFileManNodeCommand("123", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.fileEntryDate()).isEqualTo("3261204");
    assertThat(parsed.patientName()).isEqualTo("101");
    assertThat(parsed.oeRrFileNumber()).isEqualTo("101");
    assertThat(parsed.patientLocation()).isEqualTo("101");
    assertThat(parsed.toService()).isEqualTo("101");
    assertThat(parsed.from()).isEqualTo("101");
    assertThat(parsed.dateOfRequest()).isEqualTo("3261204");
    assertThat(parsed.procedureRequestType()).isEqualTo("101");
    assertThat(parsed.urgency()).isEqualTo("101");
    assertThat(parsed.placeOfConsultation()).isEqualTo("101");
    assertThat(parsed.attention()).isEqualTo("101");
    assertThat(parsed.cprsStatus()).isEqualTo("101");
    assertThat(parsed.lastActionTaken()).isEqualTo("101");
    assertThat(parsed.sendingProvider()).isEqualTo("101");
    assertThat(parsed.result()).isEqualTo("101");
    assertThat(parsed.modeOfEntry()).isEqualTo("1");
    assertThat(parsed.requestType()).isEqualTo("C");
    assertThat(parsed.serviceRenderedAsInOrOut()).isEqualTo("I");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-294", GMRC294Entity::new);
    var res = testKit.method(GMRC294Entity::upsertRecord)
        .invoke(new GMRC294Entity.RecordEntry("123", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
