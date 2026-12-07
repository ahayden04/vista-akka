package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGBT546EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGBT546() {
    var testKit = EventSourcedTestKit.of("va-east-546", DGBT546Entity::new);

    var typed = new DGBT546Entity.PrimaryRecord("1001", "va-east", "392", "3261204", "101", "101", 42.0, "101", "101", "101", 42.0, 42.0, 42.0, "101", "101", "3261204", "101", "M", "VAL_PLACEOFDEPARTURELINE1", "VAL_PLACEOFDEPARTURELINE2", "VAL_PLACEOFDEPARTURELINE3", Map.of("station", "500"));
    var r1 = testKit.method(DGBT546Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGBT546Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGBT546Entity::recordRpcCall)
        .invoke(new DGBT546Entity.RpcCommand("DGBT CLAIM DEDUCTIBLE PAID", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGBT");
    assertThat(state.packageIen()).isEqualTo(546);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGBT546Entity.FILE_SCHEMAS.size()).isEqualTo(16);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-546", DGBT546Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^101^101^42.0^101^101^101^42.0^42.0^42.0^101^101^3261204^101^M");
    var r = testKit.method(DGBT546Entity::ingestRawFileManNodes)
        .invoke(new DGBT546Entity.RawFileManNodeCommand("392", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.claimDateTime()).isEqualTo("3261204");
    assertThat(parsed.name()).isEqualTo("101");
    assertThat(parsed.eligibility()).isEqualTo("101");
    assertThat(parsed.scPercentage()).isEqualTo(42.0);
    assertThat(parsed.certificationDate()).isEqualTo("101");
    assertThat(parsed.account()).isEqualTo("101");
    assertThat(parsed.carrier()).isEqualTo("101");
    assertThat(parsed.mostEconCost()).isEqualTo(42.0);
    assertThat(parsed.deductibleAmount()).isEqualTo(42.0);
    assertThat(parsed.amountPayable()).isEqualTo(42.0);
    assertThat(parsed.division()).isEqualTo("101");
    assertThat(parsed.whoEnteredIntoFile()).isEqualTo("101");
    assertThat(parsed.dateEnteredIntoTheFile()).isEqualTo("3261204");
    assertThat(parsed.coreflsCarrier()).isEqualTo("101");
    assertThat(parsed.typeOfClaim()).isEqualTo("M");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-546", DGBT546Entity::new);
    var res = testKit.method(DGBT546Entity::upsertRecord)
        .invoke(new DGBT546Entity.RecordEntry("392", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
