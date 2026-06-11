package com.firstclub.membership.store;

import com.firstclub.membership.domain.UserProfile;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryUserProfileStore implements UserProfileStore {
  private final ConcurrentHashMap<String, UserProfile> byUserId = new ConcurrentHashMap<>();

  @Override
  public Optional<UserProfile> getByUserId(String userId) {
    return Optional.ofNullable(byUserId.get(userId));
  }

  @Override
  public UserProfile upsert(UserProfile profile) {
    byUserId.put(profile.userId(), profile);
    return profile;
  }
}
