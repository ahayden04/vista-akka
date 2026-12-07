package io.vistaakka.wave2;

import akka.javasdk.annotations.Component;
import akka.javasdk.eventsourcedentity.EventSourcedEntity;
import akka.javasdk.eventsourcedentity.EventSourcedEntityContext;
import io.vistaakka.wave2.Wave2Domain.Encounter;
import io.vistaakka.wave2.Wave2Domain.EncounterEvent;

/**
 * VistA Package PX & IHS RPMS AUPN (^AUPNVSIT File #9000010) — unified Patient Care Encounter
 * Event Sourced Entity spanning both VA Medical Centers and IHS RPMS Clinics.
 */
@Component(id = "vista-px-encounter")
public class EncounterEntity extends EventSourcedEntity<Encounter, EncounterEvent> {
  private final String id;
  public EncounterEntity(EventSourcedEntityContext ctx) { this.id = ctx.entityId(); }

  @Override
  public Encounter emptyState() { return new Encounter(id, "", "", "", "", "", "", ""); }

  public Effect<Encounter> record(Encounter enc) {
    return effects().persist(new EncounterEvent.Recorded(enc)).thenReply(s -> s);
  }

  public ReadOnlyEffect<Encounter> get() { return effects().reply(currentState()); }

  @Override
  public Encounter applyEvent(EncounterEvent evt) {
    return switch (evt) { case EncounterEvent.Recorded r -> r.encounter(); };
  }
}
