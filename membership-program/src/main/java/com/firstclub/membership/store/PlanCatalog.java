package com.firstclub.membership.store;

import com.firstclub.membership.domain.MembershipPlan;

import java.util.List;
import java.util.Optional;

public interface PlanCatalog {
  List<MembershipPlan> listPlans();

  Optional<MembershipPlan> findById(String planId);
}
