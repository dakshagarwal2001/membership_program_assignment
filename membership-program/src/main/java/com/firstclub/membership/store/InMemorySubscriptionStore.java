package com.firstclub.membership.store;

import com.firstclub.membership.domain.MembershipSubscription;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemorySubscriptionStore implements SubscriptionStore {
  private final ConcurrentHashMap<String, MembershipSubscription> currentByUserId = new ConcurrentHashMap<>();

  @Override
  public Optional<MembershipSubscription> getCurrentByUserId(String userId) {
    return Optional.ofNullable(currentByUserId.get(userId));
  }

  @Override
  public MembershipSubscription upsertCurrent(MembershipSubscription subscription) {
    currentByUserId.put(subscription.userId(), subscription);
    return subscription;
  }
}
