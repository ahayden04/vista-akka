package io.vistaakka.wave2;

import akka.javasdk.annotations.Component;
import akka.javasdk.eventsourcedentity.EventSourcedEntity;
import akka.javasdk.eventsourcedentity.EventSourcedEntityContext;
import io.vistaakka.wave2.Wave2Domain.BillingClaim;
import io.vistaakka.wave2.Wave2Domain.BillingEvent;

/** VistA Package IB (Integrated Billing, ^DGCR(399)) as an Akka Event Sourced Entity. */
@Component(id = "vista-ib-billing")
public class BillingEntity extends EventSourcedEntity<BillingClaim, BillingEvent> {
  private final String id;
  public BillingEntity(EventSourcedEntityContext ctx) { this.id = ctx.entityId(); }

  @Override
  public BillingClaim emptyState() { return new BillingClaim(id, "", "", "", 0L, "EMPTY"); }

  public Effect<BillingClaim> create(BillingClaim claim) {
    return effects().persist(new BillingEvent.Created(claim)).thenReply(s -> s);
  }

  public Effect<BillingClaim> adjudicate(String status) {
    return effects().persist(new BillingEvent.Adjudicated(status)).thenReply(s -> s);
  }

  public ReadOnlyEffect<BillingClaim> get() { return effects().reply(currentState()); }

  @Override
  public BillingClaim applyEvent(BillingEvent evt) {
    var c = currentState();
    return switch (evt) {
      case BillingEvent.Created cr -> cr.claim();
      case BillingEvent.Adjudicated adj -> new BillingClaim(c.claimId(), c.canonicalPatientId(), c.site(), c.icd10(), c.amountCents(), adj.status());
    };
  }
}
