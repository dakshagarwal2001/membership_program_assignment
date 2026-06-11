package com.firstclub.membership.store;

import com.firstclub.membership.domain.UserProfile;

import java.util.Optional;

public interface UserProfileStore {
  Optional<UserProfile> getByUserId(String userId);

  UserProfile upsert(UserProfile profile);
}
