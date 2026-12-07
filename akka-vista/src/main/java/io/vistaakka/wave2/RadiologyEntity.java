package io.vistaakka.wave2;

import akka.javasdk.annotations.Component;
import akka.javasdk.eventsourcedentity.EventSourcedEntity;
import akka.javasdk.eventsourcedentity.EventSourcedEntityContext;
import io.vistaakka.wave2.Wave2Domain.RadiologyEvent;
import io.vistaakka.wave2.Wave2Domain.RadiologyExam;

/** VistA Package RA (Radiology/Nuclear Medicine, ^RADPT File #70) as an Akka Event Sourced Entity. */
@Component(id = "vista-ra-radiology")
public class RadiologyEntity extends EventSourcedEntity<RadiologyExam, RadiologyEvent> {
  private final String id;
  public RadiologyEntity(EventSourcedEntityContext ctx) { this.id = ctx.entityId(); }

  @Override
  public RadiologyExam emptyState() { return new RadiologyExam(id, "", "", "", false, "EMPTY", ""); }

  public Effect<RadiologyExam> register(RadiologyExam exam) {
    return effects().persist(new RadiologyEvent.Registered(exam)).thenReply(s -> s);
  }

  public Effect<RadiologyExam> report(String impression) {
    return effects().persist(new RadiologyEvent.Reported("VERIFIED", impression)).thenReply(s -> s);
  }

  public ReadOnlyEffect<RadiologyExam> get() { return effects().reply(currentState()); }

  @Override
  public RadiologyExam applyEvent(RadiologyEvent evt) {
    var c = currentState();
    return switch (evt) {
      case RadiologyEvent.Registered r -> r.exam();
      case RadiologyEvent.Reported rep -> new RadiologyExam(c.examId(), c.canonicalPatientId(), c.site(), c.procedure(), c.usesIvContrast(), rep.status(), rep.impression());
    };
  }
}
