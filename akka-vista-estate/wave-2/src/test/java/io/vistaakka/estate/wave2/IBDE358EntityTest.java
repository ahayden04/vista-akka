package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IBDE358EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForIBDE358() {
    var testKit = EventSourcedTestKit.of("va-east-358", IBDE358Entity::new);

    var typed = new IBDE358Entity.PrimaryRecord("1001", "va-east", "358.6", "VAL_NAME", "VAL_ENTRYPOINT", "VAL_ROUTINE", "VAL_CUSTODIALPACKAGE", "0", "1", "1", "0", "0", "0", "101", "0", "101", "0", "0", "VAL_ALLOWEDOBJECTUSE", "0", "0", Map.of("station", "500"));
    var r1 = testKit.method(IBDE358Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(IBDE358Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(IBDE358Entity::recordRpcCall)
        .invoke(new IBDE358Entity.RpcCommand("IBDE_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("IBDE");
    assertThat(state.packageIen()).isEqualTo(358);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(IBDE358Entity.FILE_SCHEMAS.size()).isEqualTo(14);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-358", IBDE358Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_ENTRYPOINT^VAL_ROUTINE^VAL_CUSTODIALPACKAGE^0^1^1^0^0^0^101^0^101^0^0^VAL_ALLOWEDOBJECTUSE^0^0");
    var r = testKit.method(IBDE358Entity::ingestRawFileManNodes)
        .invoke(new IBDE358Entity.RawFileManNodeCommand("358.6", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.entryPoint()).isEqualTo("VAL_ENTRYPOINT");
    assertThat(parsed.routine()).isEqualTo("VAL_ROUTINE");
    assertThat(parsed.custodialPackage()).isEqualTo("VAL_CUSTODIALPACKAGE");
    assertThat(parsed.variableData()).isEqualTo("0");
    assertThat(parsed.actionType()).isEqualTo("1");
    assertThat(parsed.dataType()).isEqualTo("1");
    assertThat(parsed.printComplete()).isEqualTo("0");
    assertThat(parsed.availableYN()).isEqualTo("0");
    assertThat(parsed.healthSummary()).isEqualTo("0");
    assertThat(parsed.typeOfHealthSummary()).isEqualTo("101");
    assertThat(parsed.toolkitMember()).isEqualTo("0");
    assertThat(parsed.packageInterfaceForInput()).isEqualTo("101");
    assertThat(parsed.dynamicSelections()).isEqualTo("0");
    assertThat(parsed.doNotUseDfnAsASubscript()).isEqualTo("0");
    assertThat(parsed.allowedObjectUse()).isEqualTo("VAL_ALLOWEDOBJECTUSE");
    assertThat(parsed.askForAdditionalNarrative()).isEqualTo("0");
    assertThat(parsed.askForClinicalLexicon()).isEqualTo("0");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-358", IBDE358Entity::new);
    var res = testKit.method(IBDE358Entity::upsertRecord)
        .invoke(new IBDE358Entity.RecordEntry("358.6", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
