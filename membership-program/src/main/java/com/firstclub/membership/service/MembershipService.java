package com.firstclub.membership.service;

import com.firstclub.membership.domain.MembershipPlan;
import com.firstclub.membership.domain.MembershipSubscription;
import com.firstclub.membership.domain.MembershipTier;
import com.firstclub.membership.domain.SubscriptionStatus;
import com.firstclub.membership.store.PlanCatalog;
import com.firstclub.membership.store.SubscriptionStore;
import com.firstclub.membership.store.TierCatalog;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public final class MembershipService {
  private final PlanCatalog planCatalog;
  private final TierCatalog tierCatalog;
  private final SubscriptionStore subscriptionStore;
  private final TierEvaluator tierEvaluator;
  private final Clock clock;

  public MembershipService(
      PlanCatalog planCatalog,
      TierCatalog tierCatalog,
      SubscriptionStore subscriptionStore,
      TierEvaluator tierEvaluator,
      Clock clock
  ) {
    if (planCatalog == null) {
      throw new IllegalArgumentException("planCatalog cannot be null");
    }
    if (tierCatalog == null) {
      throw new IllegalArgumentException("tierCatalog cannot be null");
    }
    if (subscriptionStore == null) {
      throw new IllegalArgumentException("subscriptionStore cannot be null");
    }
    if (tierEvaluator == null) {
      throw new IllegalArgumentException("tierEvaluator cannot be null");
    }
    if (clock == null) {
      throw new IllegalArgumentException("clock cannot be null");
    }
    this.planCatalog = planCatalog;
    this.tierCatalog = tierCatalog;
    this.subscriptionStore = subscriptionStore;
    this.tierEvaluator = tierEvaluator;
    this.clock = clock;
  }

  public List<MembershipPlan> listPlans() {
    return planCatalog.listPlans();
  }

  public List<MembershipTier> listTiers() {
    return tierCatalog.listTiersByRankAsc();
  }

  public MembershipSubscription getCurrentSubscription(String userId) {
    return subscriptionStore.getCurrentByUserId(userId).orElse(null);
  }

  public MembershipSubscription subscribe(String userId, String planId, String tierId) {
    MembershipPlan plan = planCatalog.findById(planId)
        .orElseThrow(() -> new IllegalArgumentException("Unknown planId: " + planId));
    tierCatalog.findById(tierId)
        .orElseThrow(() -> new IllegalArgumentException("Unknown tierId: " + tierId));

    Instant now = Instant.now(clock);
    Instant endAt = now.plus(plan.duration().period());

    MembershipSubscription existing = subscriptionStore.getCurrentByUserId(userId).orElse(null);
    if (existing != null && existing.isActiveAt(now)) {
      throw new IllegalStateException("User already has an active subscription: " + existing.subscriptionId());
    }

    MembershipSubscription sub = new MembershipSubscription(
        UUID.randomUUID().toString(),
        userId,
        planId,
        tierId,
        now,
        endAt,
        SubscriptionStatus.ACTIVE
    );
    return subscriptionStore.upsertCurrent(sub);
  }

  public MembershipSubscription cancel(String userId) {
    Instant now = Instant.now(clock);
    MembershipSubscription existing = subscriptionStore.getCurrentByUserId(userId)
        .orElseThrow(() -> new IllegalStateException("No subscription found for user"));

    if (!existing.isActiveAt(now)) {
      throw new IllegalStateException("Subscription is not active");
    }

    return subscriptionStore.upsertCurrent(existing.withStatus(SubscriptionStatus.CANCELLED));
  }

  public MembershipSubscription upgradeOrDowngradeTier(String userId, String newTierId) {
    Instant now = Instant.now(clock);
    tierCatalog.findById(newTierId)
        .orElseThrow(() -> new IllegalArgumentException("Unknown tierId: " + newTierId));

    MembershipSubscription existing = subscriptionStore.getCurrentByUserId(userId)
        .orElseThrow(() -> new IllegalStateException("No subscription found for user"));

    if (!existing.isActiveAt(now)) {
      throw new IllegalStateException("Subscription is not active");
    }

    return subscriptionStore.upsertCurrent(existing.withTier(newTierId));
  }

  public MembershipSubscription refreshTierByCriteria(String userId) {
    Instant now = Instant.now(clock);
    MembershipSubscription existing = subscriptionStore.getCurrentByUserId(userId)
        .orElseThrow(() -> new IllegalStateException("No subscription found for user"));

    if (!existing.isActiveAt(now)) {
      throw new IllegalStateException("Subscription is not active");
    }

    MembershipTier best = tierEvaluator.evaluateBestEligibleTier(userId);
    if (best == null) {
      throw new IllegalStateException("No eligible tier found for user");
    }

    if (best.tierId().equals(existing.tierId())) {
      return existing;
    }

    return subscriptionStore.upsertCurrent(existing.withTier(best.tierId()));
  }
}
