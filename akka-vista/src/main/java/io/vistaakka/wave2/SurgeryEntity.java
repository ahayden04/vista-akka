package io.vistaakka.wave2;

import akka.javasdk.annotations.Component;
import akka.javasdk.eventsourcedentity.EventSourcedEntity;
import akka.javasdk.eventsourcedentity.EventSourcedEntityContext;
import io.vistaakka.wave2.Wave2Domain.SurgeryCase;
import io.vistaakka.wave2.Wave2Domain.SurgeryEvent;
import java.util.ArrayList;
import java.util.List;

/** VistA Package SRO (Surgery, ^SRF File #130) as an Akka Event Sourced Entity. */
@Component(id = "vista-sro-surgery")
public class SurgeryEntity extends EventSourcedEntity<SurgeryCase, SurgeryEvent> {
  private final String id;
  public SurgeryEntity(EventSourcedEntityContext ctx) { this.id = ctx.entityId(); }

  @Override
  public SurgeryCase emptyState() { return new SurgeryCase(id, "", "", "", "", "EMPTY", List.of()); }

  public Effect<SurgeryCase> schedule(SurgeryCase sc) {
    return effects().persist(new SurgeryEvent.Scheduled(sc)).thenReply(s -> s);
  }

  public Effect<SurgeryCase> updateStatus(SurgeryEvent.StatusUpdated cmd) {
    return effects().persist(cmd).thenReply(s -> s);
  }

  public ReadOnlyEffect<SurgeryCase> get() { return effects().reply(currentState()); }

  @Override
  public SurgeryCase applyEvent(SurgeryEvent evt) {
    var c = currentState();
    return switch (evt) {
      case SurgeryEvent.Scheduled s -> s.sc();
      case SurgeryEvent.StatusUpdated u -> {
        var list = new ArrayList<>(c.checklist());
        if (u.checklistItem() != null && !u.checklistItem().isBlank()) list.add(u.checklistItem());
        yield new SurgeryCase(c.caseId(), c.canonicalPatientId(), c.site(), c.procedure(), c.orRoom(), u.status(), List.copyOf(list));
      }
    };
  }
}
