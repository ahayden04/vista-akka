package io.vistaakka.wave2;

import akka.javasdk.annotations.Component;
import akka.javasdk.eventsourcedentity.EventSourcedEntity;
import akka.javasdk.eventsourcedentity.EventSourcedEntityContext;
import io.vistaakka.wave2.Wave2Domain.ImagingEvent;
import io.vistaakka.wave2.Wave2Domain.ImagingStudy;

/** VistA Package MAG (VistA Imaging, ^MAG(2005)) storing DICOM/object-storage refs in Akka. */
@Component(id = "vista-mag-imaging")
public class ImagingEntity extends EventSourcedEntity<ImagingStudy, ImagingEvent> {
  private final String id;
  public ImagingEntity(EventSourcedEntityContext ctx) { this.id = ctx.entityId(); }

  @Override
  public ImagingStudy emptyState() { return new ImagingStudy(id, "", "", "", "", ""); }

  public Effect<ImagingStudy> capture(ImagingStudy study) {
    return effects().persist(new ImagingEvent.Captured(study)).thenReply(s -> s);
  }

  public ReadOnlyEffect<ImagingStudy> get() { return effects().reply(currentState()); }

  @Override
  public ImagingStudy applyEvent(ImagingEvent evt) {
    return switch (evt) { case ImagingEvent.Captured c -> c.study(); };
  }
}
