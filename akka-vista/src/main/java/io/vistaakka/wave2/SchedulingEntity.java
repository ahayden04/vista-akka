package io.vistaakka.wave2;

import akka.javasdk.annotations.Component;
import akka.javasdk.eventsourcedentity.EventSourcedEntity;
import akka.javasdk.eventsourcedentity.EventSourcedEntityContext;
import io.vistaakka.wave2.Wave2Domain.Appointment;
import io.vistaakka.wave2.Wave2Domain.SchedulingEvent;

/** VistA Package SD (Scheduling, ^SC / ^DPT("S")) modernized as an Akka Event Sourced Entity. */
@Component(id = "vista-sd-scheduling")
public class SchedulingEntity extends EventSourcedEntity<Appointment, SchedulingEvent> {
  private final String id;
  public SchedulingEntity(EventSourcedEntityContext ctx) { this.id = ctx.entityId(); }

  @Override
  public Appointment emptyState() { return new Appointment(id, "", "", "", "", "EMPTY"); }

  public Effect<Appointment> book(Appointment appt) {
    return effects().persist(new SchedulingEvent.Booked(appt)).thenReply(s -> s);
  }

  public Effect<Appointment> checkIn(String timestampFm) {
    return effects().persist(new SchedulingEvent.CheckedIn(timestampFm)).thenReply(s -> s);
  }

  public ReadOnlyEffect<Appointment> get() { return effects().reply(currentState()); }

  @Override
  public Appointment applyEvent(SchedulingEvent evt) {
    var c = currentState();
    return switch (evt) {
      case SchedulingEvent.Booked b -> b.appt();
      case SchedulingEvent.CheckedIn ci -> new Appointment(c.appointmentId(), c.canonicalPatientId(), c.site(), c.clinic(), ci.timestampFm(), "CHECKED_IN");
      case SchedulingEvent.Cancelled cn -> new Appointment(c.appointmentId(), c.canonicalPatientId(), c.site(), c.clinic(), c.scheduledFm(), "CANCELLED:" + cn.reason());
    };
  }
}
