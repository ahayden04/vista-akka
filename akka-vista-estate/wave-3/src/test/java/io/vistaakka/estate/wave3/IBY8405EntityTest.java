package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IBY8405EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForIBY8405() {
    var testKit = EventSourcedTestKit.of("va-east-405", IBY8405Entity::new);

    var typed = new IBY8405Entity.PrimaryRecord("1001", "va-east", "356.19", "3261204", 42.0, 42.0, 42.0, 42.0, "3261204", 42.0, 42.0, 42.0, 42.0, "3261204", 42.0, 42.0, 42.0, 42.0, "3261204", "3261204", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(IBY8405Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(IBY8405Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(IBY8405Entity::recordRpcCall)
        .invoke(new IBY8405Entity.RpcCommand("IBY8_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("IBY8");
    assertThat(state.packageIen()).isEqualTo(405);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(IBY8405Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-405", IBY8405Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^42.0^42.0^42.0^42.0^3261204^42.0^42.0^42.0^42.0^3261204^42.0^42.0^42.0^42.0^3261204^^^^3261204");
    var r = testKit.method(IBY8405Entity::ingestRawFileManNodes)
        .invoke(new IBY8405Entity.RawFileManNodeCommand("356.19", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.monthYear()).isEqualTo("3261204");
    assertThat(parsed.currMonNoInptBills()).isEqualTo(42.0);
    assertThat(parsed.currMonAmntInptBills()).isEqualTo(42.0);
    assertThat(parsed.currMonNoOptVstsBilled()).isEqualTo(42.0);
    assertThat(parsed.currMonAmntOptBilled()).isEqualTo(42.0);
    assertThat(parsed.dateTimeCurrMonUpdated()).isEqualTo("3261204");
    assertThat(parsed.prior12MonNoInptBills()).isEqualTo(42.0);
    assertThat(parsed.prior12MonAmntInptBills()).isEqualTo(42.0);
    assertThat(parsed.prior12MonOptVstBilled()).isEqualTo(42.0);
    assertThat(parsed.prior12MonAmntOptBilled()).isEqualTo(42.0);
    assertThat(parsed.dateTimePrior12MonUpdate()).isEqualTo("3261204");
    assertThat(parsed.numberOfUnbilledInptCases()).isEqualTo(42.0);
    assertThat(parsed.averageInptBillAmount()).isEqualTo(42.0);
    assertThat(parsed.numberOfUnbilledOptCases()).isEqualTo(42.0);
    assertThat(parsed.averageOptBillAmount()).isEqualTo(42.0);
    assertThat(parsed.dateTimeUnbilledRptUpdated()).isEqualTo("3261204");
    assertThat(parsed.forMonthOf()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-405", IBY8405Entity::new);
    var res = testKit.method(IBY8405Entity::upsertRecord)
        .invoke(new IBY8405Entity.RecordEntry("356.19", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
