package io.vistaakka.wave2;

import akka.javasdk.annotations.Component;
import akka.javasdk.eventsourcedentity.EventSourcedEntity;
import akka.javasdk.eventsourcedentity.EventSourcedEntityContext;
import io.vistaakka.wave2.Wave2Domain.Consult;
import io.vistaakka.wave2.Wave2Domain.ConsultEvent;

/** VistA Package GMRC (Consult/Request Tracking, ^GMR(123)) as an Akka Event Sourced Entity. */
@Component(id = "vista-gmrc-consults")
public class ConsultsEntity extends EventSourcedEntity<Consult, ConsultEvent> {
  private final String id;
  public ConsultsEntity(EventSourcedEntityContext ctx) { this.id = ctx.entityId(); }

  @Override
  public Consult emptyState() { return new Consult(id, "", "", "", "", "EMPTY", ""); }

  public Effect<Consult> request(Consult consult) {
    return effects().persist(new ConsultEvent.Requested(consult)).thenReply(s -> s);
  }

  public Effect<Consult> complete(String notes) {
    return effects().persist(new ConsultEvent.Completed(notes)).thenReply(s -> s);
  }

  public ReadOnlyEffect<Consult> get() { return effects().reply(currentState()); }

  @Override
  public Consult applyEvent(ConsultEvent evt) {
    var c = currentState();
    return switch (evt) {
      case ConsultEvent.Requested r -> r.consult();
      case ConsultEvent.Completed comp -> new Consult(c.consultId(), c.canonicalPatientId(), c.site(), c.toService(), c.urgency(), "COMPLETED", comp.notes());
    };
  }
}
