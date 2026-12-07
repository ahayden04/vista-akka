package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PSIV115EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPSIV115() {
    var testKit = EventSourcedTestKit.of("va-east-115", PSIV115Entity::new);

    var typed = new PSIV115Entity.PrimaryRecord("1001", "va-east", "52.6", "VAL_PRINTNAME", "101", "1", 42.0, "VAL_USUALIVSCHEDULE", "VAL_ADMINISTRATIONTIMES", 42.0, "1", "VAL_MESSAGE", "VAL_CONCENTRATION", "101", "101", "1", "1", 42.0, "3261204", Map.of("station", "500"));
    var r1 = testKit.method(PSIV115Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PSIV115Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PSIV115Entity::recordRpcCall)
        .invoke(new PSIV115Entity.RpcCommand("PSIV_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PSIV");
    assertThat(state.packageIen()).isEqualTo(115);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PSIV115Entity.FILE_SCHEMAS.size()).isEqualTo(7);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-115", PSIV115Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_PRINTNAME^101^1^42.0^VAL_USUALIVSCHEDULE^VAL_ADMINISTRATIONTIMES^42.0^1^VAL_MESSAGE^VAL_CONCENTRATION^101^101^1^1^42.0");
    var r = testKit.method(PSIV115Entity::ingestRawFileManNodes)
        .invoke(new PSIV115Entity.RawFileManNodeCommand("52.6", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.printName()).isEqualTo("VAL_PRINTNAME");
    assertThat(parsed.genericDrug()).isEqualTo("101");
    assertThat(parsed.drugUnit()).isEqualTo("1");
    assertThat(parsed.numberOfDaysForIvOrder()).isEqualTo(42.0);
    assertThat(parsed.usualIvSchedule()).isEqualTo("VAL_USUALIVSCHEDULE");
    assertThat(parsed.administrationTimes()).isEqualTo("VAL_ADMINISTRATIONTIMES");
    assertThat(parsed.averageDrugCostPerUnit()).isEqualTo(42.0);
    assertThat(parsed.status()).isEqualTo("1");
    assertThat(parsed.message()).isEqualTo("VAL_MESSAGE");
    assertThat(parsed.concentration()).isEqualTo("VAL_CONCENTRATION");
    assertThat(parsed.pharmacyOrderableItem()).isEqualTo("101");
    assertThat(parsed.primaryDrug()).isEqualTo("101");
    assertThat(parsed.usedInIvFluidOrderEntry()).isEqualTo("1");
    assertThat(parsed.additiveFrequency()).isEqualTo("1");
    assertThat(parsed.strength()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-115", PSIV115Entity::new);
    var res = testKit.method(PSIV115Entity::upsertRecord)
        .invoke(new PSIV115Entity.RecordEntry("52.6", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
