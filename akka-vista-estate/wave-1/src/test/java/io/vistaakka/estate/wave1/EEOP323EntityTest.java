package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class EEOP323EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForEEOP323() {
    var testKit = EventSourcedTestKit.of("va-east-323", EEOP323Entity::new);

    var typed = new EEOP323Entity.PrimaryRecord("1001", "va-east", "785", "VAL_COMPLAINANT", "VAL_OEONUMBER", "101", "101", "VAL_POSITIONGRADE", "VAL_REPSNAME", "VAL_REPSPHONENO", "VAL_REPSSTREETADDR", "VAL_REPSCITYADDR", "101", "VAL_REPSZIPCODE", "VAL_STREETADDRESS", "VAL_CITY", "101", "VAL_ZIPCODE", "VAL_CASENO", "VAL_JOBTITLE", "101", Map.of("station", "500"));
    var r1 = testKit.method(EEOP323Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(EEOP323Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(EEOP323Entity::recordRpcCall)
        .invoke(new EEOP323Entity.RpcCommand("EEOP_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("EEOP");
    assertThat(state.packageIen()).isEqualTo(323);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(EEOP323Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-323", EEOP323Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_COMPLAINANT^VAL_OEONUMBER^101^101^VAL_POSITIONGRADE^^VAL_REPSNAME^VAL_REPSPHONENO^VAL_REPSSTREETADDR^VAL_REPSCITYADDR^101^VAL_REPSZIPCODE");
    var r = testKit.method(EEOP323Entity::ingestRawFileManNodes)
        .invoke(new EEOP323Entity.RawFileManNodeCommand("785", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.complainant()).isEqualTo("VAL_COMPLAINANT");
    assertThat(parsed.oeoNumber()).isEqualTo("VAL_OEONUMBER");
    assertThat(parsed.station()).isEqualTo("101");
    assertThat(parsed.service()).isEqualTo("101");
    assertThat(parsed.positionGrade()).isEqualTo("VAL_POSITIONGRADE");
    assertThat(parsed.repSName()).isEqualTo("VAL_REPSNAME");
    assertThat(parsed.repSPhoneNo()).isEqualTo("VAL_REPSPHONENO");
    assertThat(parsed.repSStreetAddr()).isEqualTo("VAL_REPSSTREETADDR");
    assertThat(parsed.repSCityAddr()).isEqualTo("VAL_REPSCITYADDR");
    assertThat(parsed.repSStateAddr()).isEqualTo("101");
    assertThat(parsed.repSZipCode()).isEqualTo("VAL_REPSZIPCODE");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-323", EEOP323Entity::new);
    var res = testKit.method(EEOP323Entity::upsertRecord)
        .invoke(new EEOP323Entity.RecordEntry("785", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
