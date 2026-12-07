package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GECB445EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForGECB445() {
    var testKit = EventSourcedTestKit.of("va-east-445", GECB445Entity::new);

    var typed = new GECB445Entity.PrimaryRecord("1001", "va-east", "2100.1", "VAL_DOCUMENTIDENTIFIER", "F", "3261204", "Q", "VAL_SEGMENTENTRYINFILE21012", "M", "VAL_DOCUMENTLOOKUPKEY", "VAL_DESCRIPTIONOFEVENT", "VAL_USERCOMMENTS", "VAL_ERRORS", 42.0, 42.0, "3261204", "VAL_EVENTACCEPTREJECTCODE", "VAL_SPECIALPARAMETERS", Map.of("station", "500"));
    var r1 = testKit.method(GECB445Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(GECB445Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(GECB445Entity::recordRpcCall)
        .invoke(new GECB445Entity.RpcCommand("GECB_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("GECB");
    assertThat(state.packageIen()).isEqualTo(445);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(GECB445Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-445", GECB445Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_DOCUMENTIDENTIFIER^F^3261204^Q^VAL_SEGMENTENTRYINFILE21012^M^VAL_DOCUMENTLOOKUPKEY");
    var r = testKit.method(GECB445Entity::ingestRawFileManNodes)
        .invoke(new GECB445Entity.RawFileManNodeCommand("2100.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.documentIdentifier()).isEqualTo("VAL_DOCUMENTIDENTIFIER");
    assertThat(parsed.system()).isEqualTo("F");
    assertThat(parsed.dateTimeCreated()).isEqualTo("3261204");
    assertThat(parsed.status()).isEqualTo("Q");
    assertThat(parsed.segmentEntryInFile21012()).isEqualTo("VAL_SEGMENTENTRYINFILE21012");
    assertThat(parsed.manualOrAutomatic()).isEqualTo("M");
    assertThat(parsed.documentLookupKey()).isEqualTo("VAL_DOCUMENTLOOKUPKEY");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-445", GECB445Entity::new);
    var res = testKit.method(GECB445Entity::upsertRecord)
        .invoke(new GECB445Entity.RecordEntry("2100.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
