package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGYR413EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGYR413() {
    var testKit = EventSourcedTestKit.of("va-east-413", DGYR413Entity::new);

    var typed = new DGYR413Entity.PrimaryRecord("1001", "va-east", "408.41", "3261204", "101", "101", "101", "VAL_OLDVALUE", "VAL_NEWVALUE", "101", "VAL_OLDSOURCEOFINCOMETEST", "VAL_NEWSOURCEOFINCOMETEST", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(DGYR413Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGYR413Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGYR413Entity::recordRpcCall)
        .invoke(new DGYR413Entity.RpcCommand("DGYR_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGYR");
    assertThat(state.packageIen()).isEqualTo(413);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGYR413Entity.FILE_SCHEMAS.size()).isEqualTo(7);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-413", DGYR413Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^101^101^101^VAL_OLDVALUE^VAL_NEWVALUE^101^VAL_OLDSOURCEOFINCOMETEST^VAL_NEWSOURCEOFINCOMETEST^101^^^^^^^^^101");
    var r = testKit.method(DGYR413Entity::ingestRawFileManNodes)
        .invoke(new DGYR413Entity.RawFileManNodeCommand("408.41", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.dateOfChange()).isEqualTo("3261204");
    assertThat(parsed.typeOfChange()).isEqualTo("101");
    assertThat(parsed.meansTest()).isEqualTo("101");
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.oldValue()).isEqualTo("VAL_OLDVALUE");
    assertThat(parsed.newValue()).isEqualTo("VAL_NEWVALUE");
    assertThat(parsed.editedBy()).isEqualTo("101");
    assertThat(parsed.oldSourceOfIncomeTest()).isEqualTo("VAL_OLDSOURCEOFINCOMETEST");
    assertThat(parsed.newSourceOfIncomeTest()).isEqualTo("VAL_NEWSOURCEOFINCOMETEST");
    assertThat(parsed.incomePerson()).isEqualTo("101");
    assertThat(parsed.typeOfTest()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-413", DGYR413Entity::new);
    var res = testKit.method(DGYR413Entity::upsertRecord)
        .invoke(new DGYR413Entity.RecordEntry("408.41", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
