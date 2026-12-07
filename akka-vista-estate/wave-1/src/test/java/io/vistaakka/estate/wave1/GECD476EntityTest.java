package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GECD476EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForGECD476() {
    var testKit = EventSourcedTestKit.of("va-east-476", GECD476Entity::new);

    var typed = new GECD476Entity.PrimaryRecord("1001", "va-east", "2100", "VAL_ID", "VAL_SYSTEMIDENTIFIER", "101", "101", "VAL_STATIONNUMBER", "VAL_SUFFIX", "VAL_TRANSACTIONTYPESEGMENT", "3261204", "3261204", "VAL_EDITTEMPLATENAME", "VAL_AUTOMATICTERMINATOR", "Y", "Y", "3261204", "VAL_BATCHNUMBER", "VAL_STACKDOCUMENT", 42.0, "101", Map.of("station", "500"));
    var r1 = testKit.method(GECD476Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(GECD476Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(GECD476Entity::recordRpcCall)
        .invoke(new GECD476Entity.RpcCommand("GECD_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("GECD");
    assertThat(state.packageIen()).isEqualTo(476);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(GECD476Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-476", GECD476Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_ID^VAL_SYSTEMIDENTIFIER^101^101^^VAL_STATIONNUMBER^VAL_SUFFIX^VAL_TRANSACTIONTYPESEGMENT^3261204^3261204^VAL_EDITTEMPLATENAME^VAL_AUTOMATICTERMINATOR");
    var r = testKit.method(GECD476Entity::ingestRawFileManNodes)
        .invoke(new GECD476Entity.RawFileManNodeCommand("2100", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.id()).isEqualTo("VAL_ID");
    assertThat(parsed.systemIdentifier()).isEqualTo("VAL_SYSTEMIDENTIFIER");
    assertThat(parsed.batchType()).isEqualTo("101");
    assertThat(parsed.createdBy()).isEqualTo("101");
    assertThat(parsed.stationNumber()).isEqualTo("VAL_STATIONNUMBER");
    assertThat(parsed.suffix()).isEqualTo("VAL_SUFFIX");
    assertThat(parsed.transactionTypeSegment()).isEqualTo("VAL_TRANSACTIONTYPESEGMENT");
    assertThat(parsed.amisMonthYear()).isEqualTo("3261204");
    assertThat(parsed.dateCreated()).isEqualTo("3261204");
    assertThat(parsed.editTemplateName()).isEqualTo("VAL_EDITTEMPLATENAME");
    assertThat(parsed.automaticTerminator()).isEqualTo("VAL_AUTOMATICTERMINATOR");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-476", GECD476Entity::new);
    var res = testKit.method(GECD476Entity::upsertRecord)
        .invoke(new GECD476Entity.RecordEntry("2100", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
