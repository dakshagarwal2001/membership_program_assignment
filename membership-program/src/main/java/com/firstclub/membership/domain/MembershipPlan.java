package com.firstclub.membership.domain;

import java.util.Objects;

public final class MembershipPlan {
  private final String planId;
  private final String displayName;
  private final PlanDuration duration;
  private final Money price;

  public MembershipPlan(String planId, String displayName, PlanDuration duration, Money price) {
    if (planId == null || planId.isBlank()) {
      throw new IllegalArgumentException("planId cannot be blank");
    }
    if (displayName == null || displayName.isBlank()) {
      throw new IllegalArgumentException("displayName cannot be blank");
    }
    if (duration == null) {
      throw new IllegalArgumentException("duration cannot be null");
    }
    if (price == null) {
      throw new IllegalArgumentException("price cannot be null");
    }
    this.planId = planId;
    this.displayName = displayName;
    this.duration = duration;
    this.price = price;
  }

  public String planId() {
    return planId;
  }

  public String displayName() {
    return displayName;
  }

  public PlanDuration duration() {
    return duration;
  }

  public Money price() {
    return price;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof MembershipPlan that)) {
      return false;
    }
    return Objects.equals(planId, that.planId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(planId);
  }

  @Override
  public String toString() {
    return planId + " (" + displayName + ")" + " duration=" + duration + " price=" + price;
  }
}
