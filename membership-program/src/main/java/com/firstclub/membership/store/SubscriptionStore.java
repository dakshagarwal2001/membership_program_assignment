package com.firstclub.membership.store;

import com.firstclub.membership.domain.MembershipSubscription;

import java.util.Optional;

public interface SubscriptionStore {
  Optional<MembershipSubscription> getCurrentByUserId(String userId);

  MembershipSubscription upsertCurrent(MembershipSubscription subscription);
}
