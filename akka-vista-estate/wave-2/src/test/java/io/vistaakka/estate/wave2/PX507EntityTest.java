package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PX507EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPX507() {
    var testKit = EventSourcedTestKit.of("va-east-507", PX507Entity::new);

    var typed = new PX507Entity.PrimaryRecord("1001", "va-east", "811.9", "VAL_NAME", "VAL_PRINTNAME", "VAL_DOINADVANCETIMEFRAME", "101", "1", "3261204", "VAL_IGNOREONNA", "F", "1", "3261204", "VAL_CUSTOMIZEDCOHORTLOGIC", "VAL_INTERNALPATIENTCOHORTLOGIC", 42.0, "VAL_PATIENTCOHORTFINDINGSLIST", "VAL_CUSTOMIZEDRESOLUTIONLOGIC", "VAL_INTERNALRESOLUTIONLOGIC", 42.0, "VAL_RESOLUTIONFINDINGSLIST", Map.of("station", "500"));
    var r1 = testKit.method(PX507Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PX507Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PX507Entity::recordRpcCall)
        .invoke(new PX507Entity.RpcCommand("PX SAVE DATA", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PX");
    assertThat(state.packageIen()).isEqualTo(507);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PX507Entity.FILE_SCHEMAS.size()).isEqualTo(23);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-507", PX507Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^^VAL_PRINTNAME^VAL_DOINADVANCETIMEFRAME^101^1^3261204^VAL_IGNOREONNA^F^1^3261204");
    var r = testKit.method(PX507Entity::ingestRawFileManNodes)
        .invoke(new PX507Entity.RawFileManNodeCommand("811.9", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.printName()).isEqualTo("VAL_PRINTNAME");
    assertThat(parsed.doInAdvanceTimeFrame()).isEqualTo("VAL_DOINADVANCETIMEFRAME");
    assertThat(parsed.relatedReminderGuideline()).isEqualTo("101");
    assertThat(parsed.inactiveFlag()).isEqualTo("1");
    assertThat(parsed.inactiveChangeDate()).isEqualTo("3261204");
    assertThat(parsed.ignoreOnNA()).isEqualTo("VAL_IGNOREONNA");
    assertThat(parsed.sexSpecific()).isEqualTo("F");
    assertThat(parsed.priority()).isEqualTo("1");
    assertThat(parsed.rescissionDate()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-507", PX507Entity::new);
    var res = testKit.method(PX507Entity::upsertRecord)
        .invoke(new PX507Entity.RecordEntry("811.9", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
