package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DENT58EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDENT58() {
    var testKit = EventSourcedTestKit.of("va-east-58", DENT58Entity::new);

    var typed = new DENT58Entity.PrimaryRecord("1001", "va-east", "228", "101", "3261204", "VAL_CTV", "VAL_FIELDFROMFILE221", "VAL_DATAFORFILE221", "VAL_SUBCATEGORY1", "VAL_SUBCATEGORY2", "y", "VAL_NUMSURFACES", "y", 42.0, "y", "y", "y", "C", "101", "VAL_FLAGS", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(DENT58Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DENT58Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DENT58Entity::recordRpcCall)
        .invoke(new DENT58Entity.RpcCommand("DENTV ADA CODES QUICK", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DENT");
    assertThat(state.packageIen()).isEqualTo(58);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DENT58Entity.FILE_SCHEMAS.size()).isEqualTo(26);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-58", DENT58Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^3261204^VAL_CTV^VAL_FIELDFROMFILE221^VAL_DATAFORFILE221^VAL_SUBCATEGORY1^VAL_SUBCATEGORY2^y^VAL_NUMSURFACES^y^42.0^y^y^y^C^101^VAL_FLAGS^42.0");
    var r = testKit.method(DENT58Entity::ingestRawFileManNodes)
        .invoke(new DENT58Entity.RawFileManNodeCommand("228", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.adaCode()).isEqualTo("101");
    assertThat(parsed.inactiveDate()).isEqualTo("3261204");
    assertThat(parsed.ctv()).isEqualTo("VAL_CTV");
    assertThat(parsed.fieldFromFile221()).isEqualTo("VAL_FIELDFROMFILE221");
    assertThat(parsed.dataForFile221()).isEqualTo("VAL_DATAFORFILE221");
    assertThat(parsed.subcategory1()).isEqualTo("VAL_SUBCATEGORY1");
    assertThat(parsed.subcategory2()).isEqualTo("VAL_SUBCATEGORY2");
    assertThat(parsed.quadRelated()).isEqualTo("y");
    assertThat(parsed.numSurfaces()).isEqualTo("VAL_NUMSURFACES");
    assertThat(parsed.toothRelated()).isEqualTo("y");
    assertThat(parsed.defaultCanals()).isEqualTo(42.0);
    assertThat(parsed.das()).isEqualTo("y");
    assertThat(parsed.primary()).isEqualTo("y");
    assertThat(parsed.arch()).isEqualTo("y");
    assertThat(parsed.type()).isEqualTo("C");
    assertThat(parsed.vaDssGroup()).isEqualTo("101");
    assertThat(parsed.flags()).isEqualTo("VAL_FLAGS");
    assertThat(parsed.rvu()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-58", DENT58Entity::new);
    var res = testKit.method(DENT58Entity::upsertRecord)
        .invoke(new DENT58Entity.RecordEntry("228", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
