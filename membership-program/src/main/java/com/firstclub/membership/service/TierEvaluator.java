package com.firstclub.membership.service;

import com.firstclub.membership.domain.MembershipTier;
import com.firstclub.membership.store.TierCatalog;

import java.util.List;

public final class TierEvaluator {
  private final TierCatalog tierCatalog;
  private final TierEligibilityRule eligibilityRule;

  public TierEvaluator(TierCatalog tierCatalog, TierEligibilityRule eligibilityRule) {
    if (tierCatalog == null) {
      throw new IllegalArgumentException("tierCatalog cannot be null");
    }
    if (eligibilityRule == null) {
      throw new IllegalArgumentException("eligibilityRule cannot be null");
    }
    this.tierCatalog = tierCatalog;
    this.eligibilityRule = eligibilityRule;
  }

  public List<MembershipTier> listTiersByRankAsc() {
    return tierCatalog.listTiersByRankAsc();
  }

  public MembershipTier evaluateBestEligibleTier(String userId) {
    MembershipTier best = null;
    for (MembershipTier tier : tierCatalog.listTiersByRankAsc()) {
      if (eligibilityRule.isEligible(userId, tier)) {
        best = tier;
      }
    }
    return best;
  }
}
