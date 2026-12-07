package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ISI593EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForISI593() {
    var testKit = EventSourcedTestKit.of("va-east-593", ISI593Entity::new);

    var typed = new ISI593Entity.PrimaryRecord("1001", "va-east", "9001", "VAL_NAME", "101", "VAL_NAMEMASK", "Y", 42.0, "M", "3261204", "3261204", "101", 42.0, 42.0, "VAL_CITY", "101", "Y", "1", Map.of("station", "500"));
    var r1 = testKit.method(ISI593Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ISI593Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ISI593Entity::recordRpcCall)
        .invoke(new ISI593Entity.RpcCommand("ISI IMPORT PAT", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ISI");
    assertThat(state.packageIen()).isEqualTo(593);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ISI593Entity.FILE_SCHEMAS.size()).isEqualTo(4);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-593", ISI593Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^101^VAL_NAMEMASK^Y^42.0^M^3261204^3261204^101^42.0^42.0^VAL_CITY^101^Y^1");
    var r = testKit.method(ISI593Entity::ingestRawFileManNodes)
        .invoke(new ISI593Entity.RawFileManNodeCommand("9001", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.type()).isEqualTo("101");
    assertThat(parsed.nameMask()).isEqualTo("VAL_NAMEMASK");
    assertThat(parsed.dfnName()).isEqualTo("Y");
    assertThat(parsed.ssnMask()).isEqualTo(42.0);
    assertThat(parsed.sex()).isEqualTo("M");
    assertThat(parsed.earliestDateOfBirth()).isEqualTo("3261204");
    assertThat(parsed.latestDateOfBirth()).isEqualTo("3261204");
    assertThat(parsed.maritalStatus()).isEqualTo("101");
    assertThat(parsed.zip4Mask()).isEqualTo(42.0);
    assertThat(parsed.phoneNumberResidenceMask()).isEqualTo(42.0);
    assertThat(parsed.city()).isEqualTo("VAL_CITY");
    assertThat(parsed.state()).isEqualTo("101");
    assertThat(parsed.veteran()).isEqualTo("Y");
    assertThat(parsed.employmentStatus()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-593", ISI593Entity::new);
    var res = testKit.method(ISI593Entity::upsertRecord)
        .invoke(new ISI593Entity.RecordEntry("9001", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
