package io.vistaakka.estate.common;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class VistaKernelLibTest {

  private VistaGlobalStore sampleStore() {
    return new VistaGlobalStore(Map.of(
        "DPT", Map.of(
            "101", Map.of(
                "0", "VETERAN,ELENA M^F^2650314^^^^^^666110101^^^^^1",
                ".11", "100 VETERANS WAY^^^BOSTON^MA^78701",
                ".13", "617-555-0101",
                "MPI", "1000000101V420101^1^1^^",
                "VET", "Y^1",
                ".3", "Y^50",
                ".36", "1")),
        "VA200", Map.of("1", Map.of("0", "PROGRAMMER,ONE^EC^1", "5", "7")),
        "XTV89893", Map.of("1", Map.of("0", "400^G.IRM")),
        "XTV898951", Map.of("42", Map.of("0", "OR CPRS GUI CHART")),
        "XTV89895", Map.of(
            "10", Map.of("0", "99;DIC(9.4,^42^1", "1", "PKG-VAL"),
            "11", Map.of("0", "400;DIC(4.2,^42^1", "1", "SYS-VAL"),
            "12", Map.of("0", "500;DIC(4,^42^1", "1", "DIV-VAL"),
            "13", Map.of("0", "7;DIC(49,^42^1", "1", "SRV-VAL"),
            "14", Map.of("0", "23;SC(^42^1", "1", "LOC-VAL"),
            "15", Map.of("0", "1;VA(200,^42^1", "1", "USR-VAL", "2:1", "LINE ONE", "2:2", "LINE TWO"),
            "16", Map.of("0", "999;VA(200,^42^1", "1", "OTHER-USER-SHOULD-NOT-LEAK")),
        "SC", Map.of(
            "1", Map.of("0", "PRIMARY CARE^C"),
            "23", Map.of("0", "ANTICOAGULATION CLINIC^C"))));
  }

  @Test
  void xlfdtAndXlfstrMatchLiveVistaBehavior() {
    assertThat(VistaKernelLib.fmte("2650314", "")).isEqualTo("MAR 14, 1965");
    assertThat(VistaKernelLib.fmte("2650314", "5Z")).isEqualTo("03/14/1965");
    assertThat(VistaKernelLib.fmte("3261204.0930", "2Z")).isEqualTo("12/04/26@09:30");
    assertThat(VistaKernelLib.fmAdd("3261204", 7)).isEqualTo("3261211");
    assertThat(VistaKernelLib.fmDiff("3261211", "3261204")).isEqualTo(7L);
    assertThat(VistaKernelLib.up("vista")).isEqualTo("VISTA");
    assertThat(VistaKernelLib.lj("OR", 5)).isEqualTo("OR   ");
    assertThat(VistaKernelLib.rj("42", 5)).isEqualTo("   42");
  }

  @Test
  void xparPrecedenceChainAndWpOperateDeterministically() {
    var store = sampleStore();
    var k = new VistaKernelLib(store, "1", "500");

    // Full USR -> LOC -> SRV -> DIV -> SYS -> PKG precedence
    assertThat(k.xparGet("USR^LOC.23^SRV^DIV^SYS^PKG", "OR CPRS GUI CHART", "1")).isEqualTo("USR-VAL");
    assertThat(k.xparGet("LOC.23^SRV^DIV^SYS^PKG", "OR CPRS GUI CHART", "1")).isEqualTo("LOC-VAL");
    assertThat(k.xparGet("SRV^DIV^SYS^PKG", "OR CPRS GUI CHART", "1")).isEqualTo("SRV-VAL");
    assertThat(k.xparGet("DIV^SYS^PKG", "OR CPRS GUI CHART", "1")).isEqualTo("DIV-VAL");
    assertThat(k.xparGet("SYS^PKG", "OR CPRS GUI CHART", "1")).isEqualTo("SYS-VAL");
    assertThat(k.xparGet("PKG", "OR CPRS GUI CHART", "1")).isEqualTo("PKG-VAL");

    // Different user DUZ=2 must NOT see user 1 or user 999 overrides
    var kUser2 = k.withUser("2", "500");
    assertThat(kUser2.xparGet("USR", "OR CPRS GUI CHART", "1")).isEmpty();
    assertThat(kUser2.xparGet("ALL", "OR CPRS GUI CHART", "1")).isEqualTo("DIV-VAL");

    // Word-processing parameter lines
    assertThat(k.xparGetWP("USR", "OR CPRS GUI CHART", "1")).containsExactly("LINE ONE", "LINE TWO");

    // DIQ, VADPT, MPIF001, DIC
    assertThat(k.diqGet1("2", "101", ".01", "")).isEqualTo("VETERAN,ELENA M");
    assertThat(k.diqGet1("2", "101", ".03", "")).isEqualTo("MAR 14, 1965");
    assertThat(k.diqGet1("2", "101", ".03", "I")).isEqualTo("2650314");
    assertThat(k.diqGet1("200", "1", ".01", "")).isEqualTo("PROGRAMMER,ONE");

    var dem = k.vadptDem("101");
    assertThat(dem.name()).isEqualTo("VETERAN,ELENA M");
    assertThat(dem.ssn()).isEqualTo("666110101");
    assertThat(dem.sexName()).isEqualTo("FEMALE");
    assertThat(dem.icn()).isEqualTo("1000000101V420101");

    assertThat(k.vadptAdd("101").get("city")).isEqualTo("BOSTON");
    assertThat(k.vadptElig("101").get("scPct")).isEqualTo("50");
    assertThat(k.vadptIn5("101").get("admitted")).isEqualTo("0");
    assertThat(k.mpifGetIcn("101")).isEqualTo("1000000101V420101");
    assertThat(k.dicFind("44", "ANTI", 10)).containsExactly("23^ANTICOAGULATION CLINIC");
    assertThat(store.browseByName("SC", "M", -1, 10)).containsExactly("23^ANTICOAGULATION CLINIC");
  }

  @Test
  void liveVaEastXparMatchesYottaDbOracleZeroDiff() throws Exception {
    Path full = Path.of("../../docs/data/va_east_globals_full.tsv");
    if (!Files.exists(full)) {
      full = Path.of("docs/data/va_east_globals_full.tsv");
    }
    if (!Files.exists(full)) return;

    VistaGlobalStore store = VistaGlobalStore.loadTsv(full);
    VistaKernelLib k = new VistaKernelLib(store, "1", "500");

    // Verify full XPAR overlay loaded (15,946 XTV89895 values, 1,245 XTV898951 defs, 59 ORD10098, 54 DIC49)
    assertThat(store.orderIens("XTV89895").size()).isGreaterThan(15000);
    assertThat(store.orderIens("XTV898951").size()).isGreaterThan(1200);
    assertThat(store.orderIens("ORD10098").size()).isGreaterThanOrEqualTo(59);
    assertThat(store.orderIens("DIC49").size()).isGreaterThanOrEqualTo(54);

    // 0-diff assertions verified live against va-east mumps -run VERIFY^ZVISTAXPAR
    assertThat(k.xparGet("ALL", "ORACCESS EHRACTIVE", "1")).isEqualTo("");
    assertThat(k.xparGet("ALL", "ORAM CBC QUICK ORDER", "1")).isEqualTo("1379");
    assertThat(k.xparGet("ALL", "ORB ERASE ALL", "1")).isEqualTo("1");
    assertThat(k.xparGet("ALL", "ORB PROCESSING FLAG", "3")).isEqualTo("D");
    assertThat(k.xparGet("ALL", "ORB URGENCY", "3")).isEqualTo("2");
    assertThat(k.xparGet("ALL", "SDMH NO SHOW DAYS", "1")).isEqualTo("30");
    assertThat(k.xparGet("ALL", "SDSC SITE PARAMETER", "1")).isEqualTo("30");

    // Entity isolation verified live against va-east
    assertThat(k.xparGet("PKG", "ORB URGENCY", "3")).isEqualTo("2");
    assertThat(k.xparGet("SYS", "ORB URGENCY", "3")).isEqualTo("");
    assertThat(k.xparGet("USR", "ORB URGENCY", "3")).isEqualTo("");

    // GETLST & GETWP verified live against va-east
    List<String> pcStopCodes = k.xparGetList("ALL", "SDEC PRIMARY CARE STOP CODES");
    assertThat(pcStopCodes).containsExactly("262^1", "274^1", "354^1");

    List<String> dentvWp = k.xparGetWP("ALL", "DENTV TP NOTE SEQUENCE", "1");
    assertThat(dentvWp).startsWith("DIAGNOSTIC FINDINGS", "PLANNED ITEMS", "COMPLETED ITEMS");
  }
}
