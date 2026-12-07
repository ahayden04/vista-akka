package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RCNR361EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForRCNR361() {
    var testKit = EventSourcedTestKit.of("va-east-361", RCNR361Entity::new);

    var typed = new RCNR361Entity.PrimaryRecord("1001", "va-east", "344.1", "VAL_TICKET", "3261204", "3261204", 42.0, "VAL_BANKTRACENUMBER", "101", "3261204", "101", "3261204", "101", "3261204", "1", "101", "VAL_AGENCYLOCATIONCODE", "3261204", "3261204", "101", "VAL_FMSDOCUMENTNUMBER", Map.of("station", "500"));
    var r1 = testKit.method(RCNR361Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(RCNR361Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(RCNR361Entity::recordRpcCall)
        .invoke(new RCNR361Entity.RpcCommand("RCNR_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("RCNR");
    assertThat(state.packageIen()).isEqualTo(361);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(RCNR361Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-361", RCNR361Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_TICKET^3261204^3261204^42.0^VAL_BANKTRACENUMBER^101^3261204^101^3261204^101^3261204^1^101^VAL_AGENCYLOCATIONCODE^3261204^3261204^101");
    var r = testKit.method(RCNR361Entity::ingestRawFileManNodes)
        .invoke(new RCNR361Entity.RawFileManNodeCommand("344.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.ticket()).isEqualTo("VAL_TICKET");
    assertThat(parsed.datePresentedToBank()).isEqualTo("3261204");
    assertThat(parsed.bankDepositDate()).isEqualTo("3261204");
    assertThat(parsed.amountOfDeposit()).isEqualTo(42.0);
    assertThat(parsed.bankTraceNumber()).isEqualTo("VAL_BANKTRACENUMBER");
    assertThat(parsed.openedBy()).isEqualTo("101");
    assertThat(parsed.dateTimeOpened()).isEqualTo("3261204");
    assertThat(parsed.depositedBy()).isEqualTo("101");
    assertThat(parsed.dateTimeDeposited()).isEqualTo("3261204");
    assertThat(parsed.confirmedBy()).isEqualTo("101");
    assertThat(parsed.dateTimeConfirmed()).isEqualTo("3261204");
    assertThat(parsed.status()).isEqualTo("1");
    assertThat(parsed.bank()).isEqualTo("101");
    assertThat(parsed.agencyLocationCode()).isEqualTo("VAL_AGENCYLOCATIONCODE");
    assertThat(parsed.startDateTime()).isEqualTo("3261204");
    assertThat(parsed.endDateTime()).isEqualTo("3261204");
    assertThat(parsed.agencyTitle()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-361", RCNR361Entity::new);
    var res = testKit.method(RCNR361Entity::upsertRecord)
        .invoke(new RCNR361Entity.RecordEntry("344.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
