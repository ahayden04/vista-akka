package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGYG300EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGYG300() {
    var testKit = EventSourcedTestKit.of("va-east-300", DGYG300Entity::new);

    var typed = new DGYG300Entity.PrimaryRecord("1001", "va-east", "408.41", "3261204", "101", "101", "101", "VAL_OLDVALUE", "VAL_NEWVALUE", "101", "VAL_OLDSOURCEOFINCOMETEST", "VAL_NEWSOURCEOFINCOMETEST", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(DGYG300Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGYG300Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGYG300Entity::recordRpcCall)
        .invoke(new DGYG300Entity.RpcCommand("DGYG_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGYG");
    assertThat(state.packageIen()).isEqualTo(300);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGYG300Entity.FILE_SCHEMAS.size()).isEqualTo(8);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-300", DGYG300Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^101^101^101^VAL_OLDVALUE^VAL_NEWVALUE^101^VAL_OLDSOURCEOFINCOMETEST^VAL_NEWSOURCEOFINCOMETEST^101^^^^^^^^^101");
    var r = testKit.method(DGYG300Entity::ingestRawFileManNodes)
        .invoke(new DGYG300Entity.RawFileManNodeCommand("408.41", "2002", "va-east", rawNodes));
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
    var testKit = EventSourcedTestKit.of("va-east-neg-300", DGYG300Entity::new);
    var res = testKit.method(DGYG300Entity::upsertRecord)
        .invoke(new DGYG300Entity.RecordEntry("408.41", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
