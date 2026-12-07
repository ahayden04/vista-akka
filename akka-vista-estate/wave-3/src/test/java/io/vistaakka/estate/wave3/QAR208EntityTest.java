package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class QAR208EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForQAR208() {
    var testKit = EventSourcedTestKit.of("va-east-208", QAR208Entity::new);

    var typed = new QAR208Entity.PrimaryRecord("1001", "va-east", "453", "VAL_APPLICANTNAME", "VAL_SOCIALSECURITYNUMBER", "VAL_STREETADDRESS", "VAL_CITY", "101", "VAL_ZIPCODE", "VAL_HOMETELEPHONENUMBER", "VAL_DAYTIMETELEPHONENUMBER", "1", "3261204", "1", "VAL_REFERENCEA", "VAL_AADDRESS1", "VAL_AADDRESS2", "VAL_ACITY", "101", "VAL_AZIP", "VAL_REFERENCEB", Map.of("station", "500"));
    var r1 = testKit.method(QAR208Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(QAR208Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(QAR208Entity::recordRpcCall)
        .invoke(new QAR208Entity.RpcCommand("QAR_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("QAR");
    assertThat(state.packageIen()).isEqualTo(208);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(QAR208Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-208", QAR208Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_APPLICANTNAME^VAL_SOCIALSECURITYNUMBER^VAL_STREETADDRESS^VAL_CITY^101^VAL_ZIPCODE^VAL_HOMETELEPHONENUMBER^VAL_DAYTIMETELEPHONENUMBER^1^^^3261204");
    var r = testKit.method(QAR208Entity::ingestRawFileManNodes)
        .invoke(new QAR208Entity.RawFileManNodeCommand("453", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.applicantName()).isEqualTo("VAL_APPLICANTNAME");
    assertThat(parsed.socialSecurityNumber()).isEqualTo("VAL_SOCIALSECURITYNUMBER");
    assertThat(parsed.streetAddress()).isEqualTo("VAL_STREETADDRESS");
    assertThat(parsed.city()).isEqualTo("VAL_CITY");
    assertThat(parsed.state()).isEqualTo("101");
    assertThat(parsed.zipCode()).isEqualTo("VAL_ZIPCODE");
    assertThat(parsed.homeTelephoneNumber()).isEqualTo("VAL_HOMETELEPHONENUMBER");
    assertThat(parsed.daytimeTelephoneNumber()).isEqualTo("VAL_DAYTIMETELEPHONENUMBER");
    assertThat(parsed.citizenship()).isEqualTo("1");
    assertThat(parsed.dateOfBirth()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-208", QAR208Entity::new);
    var res = testKit.method(QAR208Entity::upsertRecord)
        .invoke(new QAR208Entity.RecordEntry("453", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
