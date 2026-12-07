package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PRPX196EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPRPX196() {
    var testKit = EventSourcedTestKit.of("va-east-196", PRPX196Entity::new);

    var typed = new PRPX196Entity.PrimaryRecord("1001", "va-east", "470", "101", "A", "L", "A", "Y", 42.0, 42.0, 42.0, "101", 42.0, "3261204", "3261204", "101", "1", 42.0, 42.0, 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(PRPX196Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PRPX196Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PRPX196Entity::recordRpcCall)
        .invoke(new PRPX196Entity.RpcCommand("PRPX_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PRPX");
    assertThat(state.packageIen()).isEqualTo(196);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PRPX196Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-196", PRPX196Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^A^L^A^Y^42.0^42.0^42.0^101^42.0^3261204^3261204^101^1");
    var r = testKit.method(PRPX196Entity::ingestRawFileManNodes)
        .invoke(new PRPX196Entity.RawFileManNodeCommand("470", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("101");
    assertThat(parsed.accountStatus()).isEqualTo("A");
    assertThat(parsed.patientType()).isEqualTo("L");
    assertThat(parsed.patientStatus()).isEqualTo("A");
    assertThat(parsed.indigent()).isEqualTo("Y");
    assertThat(parsed.apportionee()).isEqualTo(42.0);
    assertThat(parsed.guardian()).isEqualTo(42.0);
    assertThat(parsed.institutionalAward()).isEqualTo(42.0);
    assertThat(parsed.regionalOffice()).isEqualTo("101");
    assertThat(parsed.otherAssets()).isEqualTo(42.0);
    assertThat(parsed.dateOfLastTransaction()).isEqualTo("3261204");
    assertThat(parsed.dateOfCurrentRestriction()).isEqualTo("3261204");
    assertThat(parsed.providerAuthRestrict()).isEqualTo("101");
    assertThat(parsed.providerConverted()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-196", PRPX196Entity::new);
    var res = testKit.method(PRPX196Entity::upsertRecord)
        .invoke(new PRPX196Entity.RecordEntry("470", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
