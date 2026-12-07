package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ONC2272EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForONC2272() {
    var testKit = EventSourcedTestKit.of("va-east-272", ONC2272Entity::new);

    var typed = new ONC2272Entity.PrimaryRecord("1001", "va-east", "160", "101", 42.0, "VAL_REGIONALNO", "VAL_CENTRALNO", "101", "101", "0", "1", 42.0, "Y", "Y", "Y", "Y", "Y", "101", "101", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(ONC2272Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ONC2272Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ONC2272Entity::recordRpcCall)
        .invoke(new ONC2272Entity.RpcCommand("ONC2_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ONC2");
    assertThat(state.packageIen()).isEqualTo(272);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ONC2272Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-272", ONC2272Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^42.0^VAL_REGIONALNO^VAL_CENTRALNO^101^101^0^1^42.0^Y^Y^Y^Y^Y^101^101^101^101");
    var r = testKit.method(ONC2272Entity::ingestRawFileManNodes)
        .invoke(new ONC2272Entity.RawFileManNodeCommand("160", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("101");
    assertThat(parsed.lrdfn()).isEqualTo(42.0);
    assertThat(parsed.regionalNo()).isEqualTo("VAL_REGIONALNO");
    assertThat(parsed.centralNo()).isEqualTo("VAL_CENTRALNO");
    assertThat(parsed.placeOfBirth()).isEqualTo("101");
    assertThat(parsed.race1()).isEqualTo("101");
    assertThat(parsed.spanishOrigin()).isEqualTo("0");
    assertThat(parsed.sex()).isEqualTo("1");
    assertThat(parsed.priority()).isEqualTo(42.0);
    assertThat(parsed.exposureAgentOrange()).isEqualTo("Y");
    assertThat(parsed.exposureIonizingRadiation()).isEqualTo("Y");
    assertThat(parsed.persianGulfService()).isEqualTo("Y");
    assertThat(parsed.exposureChemical()).isEqualTo("Y");
    assertThat(parsed.exposureAsbestos()).isEqualTo("Y");
    assertThat(parsed.race2()).isEqualTo("101");
    assertThat(parsed.race3()).isEqualTo("101");
    assertThat(parsed.race4()).isEqualTo("101");
    assertThat(parsed.race5()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-272", ONC2272Entity::new);
    var res = testKit.method(ONC2272Entity::upsertRecord)
        .invoke(new ONC2272Entity.RecordEntry("160", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
