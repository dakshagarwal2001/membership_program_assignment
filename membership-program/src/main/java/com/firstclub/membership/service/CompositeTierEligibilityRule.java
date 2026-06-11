package com.firstclub.membership.service;

import com.firstclub.membership.domain.MembershipTier;

import java.util.List;

public final class CompositeTierEligibilityRule implements TierEligibilityRule {
  private final List<TierEligibilityRule> rules;

  public CompositeTierEligibilityRule(List<TierEligibilityRule> rules) {
    if (rules == null) {
      throw new IllegalArgumentException("rules cannot be null");
    }
    this.rules = List.copyOf(rules);
  }

  @Override
  public boolean isEligible(String userId, MembershipTier tier) {
    for (TierEligibilityRule rule : rules) {
      if (!rule.isEligible(userId, tier)) {
        return false;
      }
    }
    return true;
  }
}
