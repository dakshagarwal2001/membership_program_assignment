package com.firstclub.membership.service;

import com.firstclub.membership.domain.MembershipTier;

public interface TierEligibilityRule {
  boolean isEligible(String userId, MembershipTier tier);
}
