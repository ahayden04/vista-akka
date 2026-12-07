package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class Z17EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForZ17() {
    var testKit = EventSourcedTestKit.of("va-east-17", Z17Entity::new);

    var typed = new Z17Entity.PrimaryRecord("1001", "va-east", "14.4", "VAL_ENTRYPOINT", "VAL_ROUTINENAME", "101", "VAL_REQUESTEDUCI", "VAL_CREATIONTIMEH", "VAL_SCHEDULEDRUNTIMEH", "VAL_TYPEOFTASK", 42.0, "VAL_OPTIONNAME", "VAL_CREATORNAME", "VAL_CREATIONUCI", "VAL_CREATIONVOLUMESET", "VAL_RESERVED", "VAL_REQUESTEDVOLUMESET", 42.0, "VAL_ORIGINALCREATEDATEH", 42.0, "VAL_ORIGINALDESTINATIONUCI", Map.of("station", "500"));
    var r1 = testKit.method(Z17Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(Z17Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(Z17Entity::recordRpcCall)
        .invoke(new Z17Entity.RpcCommand("%Z_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("%Z");
    assertThat(state.packageIen()).isEqualTo(17);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(Z17Entity.FILE_SCHEMAS.size()).isEqualTo(7);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-17", Z17Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_ENTRYPOINT^VAL_ROUTINENAME^101^VAL_REQUESTEDUCI^VAL_CREATIONTIMEH^VAL_SCHEDULEDRUNTIMEH^VAL_TYPEOFTASK^42.0^VAL_OPTIONNAME^VAL_CREATORNAME^VAL_CREATIONUCI^VAL_CREATIONVOLUMESET^VAL_RESERVED^VAL_REQUESTEDVOLUMESET^42.0^VAL_ORIGINALCREATEDATEH");
    var r = testKit.method(Z17Entity::ingestRawFileManNodes)
        .invoke(new Z17Entity.RawFileManNodeCommand("14.4", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.entryPoint()).isEqualTo("VAL_ENTRYPOINT");
    assertThat(parsed.routineName()).isEqualTo("VAL_ROUTINENAME");
    assertThat(parsed.user()).isEqualTo("101");
    assertThat(parsed.requestedUci()).isEqualTo("VAL_REQUESTEDUCI");
    assertThat(parsed.creationTimeH()).isEqualTo("VAL_CREATIONTIMEH");
    assertThat(parsed.scheduledRunTimeH()).isEqualTo("VAL_SCHEDULEDRUNTIMEH");
    assertThat(parsed.typeOfTask()).isEqualTo("VAL_TYPEOFTASK");
    assertThat(parsed.optionNumber()).isEqualTo(42.0);
    assertThat(parsed.optionName()).isEqualTo("VAL_OPTIONNAME");
    assertThat(parsed.creatorName()).isEqualTo("VAL_CREATORNAME");
    assertThat(parsed.creationUci()).isEqualTo("VAL_CREATIONUCI");
    assertThat(parsed.creationVolumeSet()).isEqualTo("VAL_CREATIONVOLUMESET");
    assertThat(parsed.reserved()).isEqualTo("VAL_RESERVED");
    assertThat(parsed.requestedVolumeSet()).isEqualTo("VAL_REQUESTEDVOLUMESET");
    assertThat(parsed.priority()).isEqualTo(42.0);
    assertThat(parsed.originalCreateDateH()).isEqualTo("VAL_ORIGINALCREATEDATEH");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-17", Z17Entity::new);
    var res = testKit.method(Z17Entity::upsertRecord)
        .invoke(new Z17Entity.RecordEntry("14.4", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
