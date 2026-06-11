package com.firstclub.membership.domain;

import java.time.Instant;
import java.util.Objects;

public final class MembershipSubscription {
  private final String subscriptionId;
  private final String userId;
  private final String planId;
  private final String tierId;
  private final Instant startAt;
  private final Instant endAt;
  private final SubscriptionStatus status;

  public MembershipSubscription(
      String subscriptionId,
      String userId,
      String planId,
      String tierId,
      Instant startAt,
      Instant endAt,
      SubscriptionStatus status
  ) {
    if (subscriptionId == null || subscriptionId.isBlank()) {
      throw new IllegalArgumentException("subscriptionId cannot be blank");
    }
    if (userId == null || userId.isBlank()) {
      throw new IllegalArgumentException("userId cannot be blank");
    }
    if (planId == null || planId.isBlank()) {
      throw new IllegalArgumentException("planId cannot be blank");
    }
    if (tierId == null || tierId.isBlank()) {
      throw new IllegalArgumentException("tierId cannot be blank");
    }
    if (startAt == null) {
      throw new IllegalArgumentException("startAt cannot be null");
    }
    if (endAt == null) {
      throw new IllegalArgumentException("endAt cannot be null");
    }
    if (status == null) {
      throw new IllegalArgumentException("status cannot be null");
    }

    this.subscriptionId = subscriptionId;
    this.userId = userId;
    this.planId = planId;
    this.tierId = tierId;
    this.startAt = startAt;
    this.endAt = endAt;
    this.status = status;
  }

  public String subscriptionId() {
    return subscriptionId;
  }

  public String userId() {
    return userId;
  }

  public String planId() {
    return planId;
  }

  public String tierId() {
    return tierId;
  }

  public Instant startAt() {
    return startAt;
  }

  public Instant endAt() {
    return endAt;
  }

  public SubscriptionStatus status() {
    return status;
  }

  public MembershipSubscription withTier(String newTierId) {
    return new MembershipSubscription(subscriptionId, userId, planId, newTierId, startAt, endAt, status);
  }

  public MembershipSubscription withStatus(SubscriptionStatus newStatus) {
    return new MembershipSubscription(subscriptionId, userId, planId, tierId, startAt, endAt, newStatus);
  }

  public boolean isActiveAt(Instant now) {
    return status == SubscriptionStatus.ACTIVE && now.isBefore(endAt);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof MembershipSubscription that)) {
      return false;
    }
    return Objects.equals(subscriptionId, that.subscriptionId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(subscriptionId);
  }

  @Override
  public String toString() {
    return "MembershipSubscription{" +
        "subscriptionId='" + subscriptionId + '\'' +
        ", userId='" + userId + '\'' +
        ", planId='" + planId + '\'' +
        ", tierId='" + tierId + '\'' +
        ", startAt=" + startAt +
        ", endAt=" + endAt +
        ", status=" + status +
        '}';
  }
}
