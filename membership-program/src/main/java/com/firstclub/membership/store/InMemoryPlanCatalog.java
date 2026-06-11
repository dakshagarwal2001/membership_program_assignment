package com.firstclub.membership.store;

import com.firstclub.membership.domain.MembershipPlan;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryPlanCatalog implements PlanCatalog {
  private final Map<String, MembershipPlan> byId;

  public InMemoryPlanCatalog(List<MembershipPlan> plans) {
    if (plans == null) {
      throw new IllegalArgumentException("plans cannot be null");
    }
    Map<String, MembershipPlan> tmp = new ConcurrentHashMap<>();
    for (MembershipPlan plan : plans) {
      tmp.put(plan.planId(), plan);
    }
    this.byId = tmp;
  }

  @Override
  public List<MembershipPlan> listPlans() {
    return byId.values().stream().toList();
  }

  @Override
  public Optional<MembershipPlan> findById(String planId) {
    return Optional.ofNullable(byId.get(planId));
  }
}
