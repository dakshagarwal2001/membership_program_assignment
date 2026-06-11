package com.firstclub.membership.service.rules;

import com.firstclub.membership.domain.MembershipTier;
import com.firstclub.membership.domain.UserProfile;
import com.firstclub.membership.service.TierEligibilityRule;
import com.firstclub.membership.store.UserProfileStore;

public final class RequiredCohortRule implements TierEligibilityRule {
  private final UserProfileStore userProfileStore;
  private final String tierId;
  private final String requiredCohort;

  public RequiredCohortRule(UserProfileStore userProfileStore, String tierId, String requiredCohort) {
    if (userProfileStore == null) {
      throw new IllegalArgumentException("userProfileStore cannot be null");
    }
    if (tierId == null || tierId.isBlank()) {
      throw new IllegalArgumentException("tierId cannot be blank");
    }
    if (requiredCohort == null || requiredCohort.isBlank()) {
      throw new IllegalArgumentException("requiredCohort cannot be blank");
    }
    this.userProfileStore = userProfileStore;
    this.tierId = tierId;
    this.requiredCohort = requiredCohort;
  }

  @Override
  public boolean isEligible(String userId, MembershipTier tier) {
    if (!tierId.equals(tier.tierId())) {
      return true;
    }
    UserProfile profile = userProfileStore.getByUserId(userId).orElse(null);
    if (profile == null) {
      return false;
    }
    if (profile.cohort() == null) {
      return false;
    }
    return requiredCohort.equals(profile.cohort());
  }
}
