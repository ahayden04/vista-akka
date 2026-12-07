package io.vistaakka.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Pure domain models for the federated VistA -> Akka Clinical Spine.
 * Zero Akka framework imports (Constitution Principle II: Domain Independence).
 */
public final class ClinicalModels {
  private ClinicalModels() {}

  public record SiteIdentity(
      String site,
      String station,
      String facility,
      String dfn,
      String name,
      String sex,
      @JsonProperty("dob_fm") String dobFm,
      String ssn,
      String icn,
      String city,
      String state) {

    public String maskedSsn() {
      if (ssn == null || ssn.length() < 4) return "***-**-****";
      return "***-**-" + ssn.substring(ssn.length() - 4);
    }

    public String siteKey() {
      return site + ":" + dfn;
    }
  }

  public record AllergyRecord(
      String site,
      String station,
      String ien,
      String dfn,
      String reactant,
      String type,
      String severity,
      String symptom,
      @JsonProperty("observed_fm") String observedFm) {}

  public record VitalRecord(
      String site,
      String station,
      String ien,
      String dfn,
      String type,
      String rate,
      String units,
      @JsonProperty("taken_fm") String takenFm) {}

  public record MedicationRecord(
      String site,
      String station,
      String ien,
      String dfn,
      @JsonProperty("rx_number") String rxNumber,
      String drug,
      String rxnorm,
      String sig,
      String status) {}

  public record LabRecord(
      String site,
      String station,
      String dfn,
      String idt,
      String test,
      String loinc,
      String value,
      String units,
      String flag,
      @JsonProperty("ref_range") String refRange) {}

  public record OrderRecord(
      String site,
      String station,
      String ien,
      String dfn,
      String text,
      @JsonProperty("package") String pkg,
      String status,
      @JsonProperty("start_fm") String startFm) {}

  public record NoteRecord(
      String site,
      String station,
      String ien,
      String dfn,
      String title,
      @JsonProperty("date_fm") String dateFm,
      String body) {}

  public record UnifiedChart(
      String canonicalId,
      String icn,
      String primaryName,
      String sex,
      String dobFm,
      String ssn,
      boolean merged,
      String mergedIntoId,
      long eventSequence,
      List<SiteIdentity> siteIdentities,
      List<AllergyRecord> allergies,
      List<VitalRecord> vitals,
      List<MedicationRecord> medications,
      List<LabRecord> labs,
      List<OrderRecord> orders,
      List<NoteRecord> notes) {

    public static UnifiedChart empty(String canonicalId) {
      return new UnifiedChart(
          canonicalId, "", "", "", "", "", false, "", 0L,
          List.of(), List.of(), List.of(), List.of(), List.of(), List.of(), List.of());
    }

    public UnifiedChart linkIdentity(SiteIdentity id) {
      Map<String, SiteIdentity> map = new LinkedHashMap<>();
      for (var existing : siteIdentities) map.put(existing.siteKey(), existing);
      map.put(id.siteKey(), id);
      var newIcn = (icn == null || icn.isBlank()) ? id.icn() : icn;
      var newName = (primaryName == null || primaryName.isBlank()) ? id.name() : primaryName;
      var newSex = (sex == null || sex.isBlank()) ? id.sex() : sex;
      var newDob = (dobFm == null || dobFm.isBlank()) ? id.dobFm() : dobFm;
      var newSsn = (ssn == null || ssn.isBlank()) ? id.ssn() : ssn;
      return new UnifiedChart(
          canonicalId, newIcn, newName, newSex, newDob, newSsn, merged, mergedIntoId,
          eventSequence + 1,
          List.copyOf(map.values()), allergies, vitals, medications, labs, orders, notes);
    }

    public UnifiedChart upsertAllergy(AllergyRecord rec) {
      Map<String, AllergyRecord> map = new LinkedHashMap<>();
      for (var x : allergies) map.put(x.site() + ":" + x.ien(), x);
      map.put(rec.site() + ":" + rec.ien(), rec);
      var list = new ArrayList<>(map.values());
      list.sort(Comparator.comparing(AllergyRecord::site).thenComparing(AllergyRecord::ien));
      return new UnifiedChart(
          canonicalId, icn, primaryName, sex, dobFm, ssn, merged, mergedIntoId,
          eventSequence + 1,
          siteIdentities, List.copyOf(list), vitals, medications, labs, orders, notes);
    }

    public UnifiedChart upsertVital(VitalRecord rec) {
      Map<String, VitalRecord> map = new LinkedHashMap<>();
      for (var x : vitals) map.put(x.site() + ":" + x.ien(), x);
      map.put(rec.site() + ":" + rec.ien(), rec);
      var list = new ArrayList<>(map.values());
      list.sort(Comparator.comparing(VitalRecord::site).thenComparing(VitalRecord::ien));
      return new UnifiedChart(
          canonicalId, icn, primaryName, sex, dobFm, ssn, merged, mergedIntoId,
          eventSequence + 1,
          siteIdentities, allergies, List.copyOf(list), medications, labs, orders, notes);
    }

    public UnifiedChart upsertMedication(MedicationRecord rec) {
      Map<String, MedicationRecord> map = new LinkedHashMap<>();
      for (var x : medications) map.put(x.site() + ":" + x.ien(), x);
      map.put(rec.site() + ":" + rec.ien(), rec);
      var list = new ArrayList<>(map.values());
      list.sort(Comparator.comparing(MedicationRecord::site).thenComparing(MedicationRecord::ien));
      return new UnifiedChart(
          canonicalId, icn, primaryName, sex, dobFm, ssn, merged, mergedIntoId,
          eventSequence + 1,
          siteIdentities, allergies, vitals, List.copyOf(list), labs, orders, notes);
    }

    public UnifiedChart upsertLab(LabRecord rec) {
      Map<String, LabRecord> map = new LinkedHashMap<>();
      for (var x : labs) map.put(x.site() + ":" + x.dfn() + ":" + x.idt() + ":" + x.test(), x);
      map.put(rec.site() + ":" + rec.dfn() + ":" + rec.idt() + ":" + rec.test(), rec);
      var list = new ArrayList<>(map.values());
      list.sort(Comparator.comparing(LabRecord::site).thenComparing(LabRecord::idt).thenComparing(LabRecord::test));
      return new UnifiedChart(
          canonicalId, icn, primaryName, sex, dobFm, ssn, merged, mergedIntoId,
          eventSequence + 1,
          siteIdentities, allergies, vitals, medications, List.copyOf(list), orders, notes);
    }

    public UnifiedChart upsertOrder(OrderRecord rec) {
      Map<String, OrderRecord> map = new LinkedHashMap<>();
      for (var x : orders) map.put(x.site() + ":" + x.ien(), x);
      map.put(rec.site() + ":" + rec.ien(), rec);
      var list = new ArrayList<>(map.values());
      list.sort(Comparator.comparing(OrderRecord::site).thenComparing(OrderRecord::ien));
      return new UnifiedChart(
          canonicalId, icn, primaryName, sex, dobFm, ssn, merged, mergedIntoId,
          eventSequence + 1,
          siteIdentities, allergies, vitals, medications, labs, List.copyOf(list), notes);
    }

    public UnifiedChart upsertNote(NoteRecord rec) {
      Map<String, NoteRecord> map = new LinkedHashMap<>();
      for (var x : notes) map.put(x.site() + ":" + x.ien(), x);
      map.put(rec.site() + ":" + rec.ien(), rec);
      var list = new ArrayList<>(map.values());
      list.sort(Comparator.comparing(NoteRecord::site).thenComparing(NoteRecord::ien));
      return new UnifiedChart(
          canonicalId, icn, primaryName, sex, dobFm, ssn, merged, mergedIntoId,
          eventSequence + 1,
          siteIdentities, allergies, vitals, medications, labs, orders, List.copyOf(list));
    }

    public UnifiedChart markMergedInto(String targetCanonicalId) {
      return new UnifiedChart(
          canonicalId, icn, primaryName, sex, dobFm, ssn, true, targetCanonicalId,
          eventSequence + 1,
          siteIdentities, allergies, vitals, medications, labs, orders, notes);
    }

    public UnifiedChart absorb(UnifiedChart other) {
      UnifiedChart cur = this;
      for (var id : other.siteIdentities()) cur = cur.linkIdentity(id);
      for (var a : other.allergies()) cur = cur.upsertAllergy(a);
      for (var v : other.vitals()) cur = cur.upsertVital(v);
      for (var m : other.medications()) cur = cur.upsertMedication(m);
      for (var l : other.labs()) cur = cur.upsertLab(l);
      for (var o : other.orders()) cur = cur.upsertOrder(o);
      for (var n : other.notes()) cur = cur.upsertNote(n);
      return cur;
    }

    public String maskedSsn() {
      if (ssn == null || ssn.length() < 4) return "***-**-****";
      return "***-**-" + ssn.substring(ssn.length() - 4);
    }

    public List<String> sites() {
      return siteIdentities.stream().map(SiteIdentity::site).distinct().sorted().toList();
    }
  }
}
