package io.vistaakka.wave2;

import akka.javasdk.annotations.Component;
import akka.javasdk.eventsourcedentity.EventSourcedEntity;
import akka.javasdk.eventsourcedentity.EventSourcedEntityContext;
import io.vistaakka.wave2.Wave2Domain.ProstheticsEvent;
import io.vistaakka.wave2.Wave2Domain.ProstheticsOrder;

/** VistA Package RMPR (Prosthetics, ^RMPR(660)) as an Akka Event Sourced Entity. */
@Component(id = "vista-rmpr-prosthetics")
public class ProstheticsEntity extends EventSourcedEntity<ProstheticsOrder, ProstheticsEvent> {
  private final String id;
  public ProstheticsEntity(EventSourcedEntityContext ctx) { this.id = ctx.entityId(); }

  @Override
  public ProstheticsOrder emptyState() { return new ProstheticsOrder(id, "", "", "", "", "EMPTY"); }

  public Effect<ProstheticsOrder> create(ProstheticsOrder order) {
    return effects().persist(new ProstheticsEvent.Created(order)).thenReply(s -> s);
  }

  public Effect<ProstheticsOrder> dispense() {
    return effects().persist(new ProstheticsEvent.Dispensed("DISPENSED")).thenReply(s -> s);
  }

  public ReadOnlyEffect<ProstheticsOrder> get() { return effects().reply(currentState()); }

  @Override
  public ProstheticsOrder applyEvent(ProstheticsEvent evt) {
    var c = currentState();
    return switch (evt) {
      case ProstheticsEvent.Created cr -> cr.order();
      case ProstheticsEvent.Dispensed d -> new ProstheticsOrder(c.orderId(), c.canonicalPatientId(), c.site(), c.hcpcsCode(), c.itemDescription(), d.status());
    };
  }
}
