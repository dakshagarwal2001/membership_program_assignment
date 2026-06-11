package com.firstclub.membership.domain;

import java.util.Objects;

public final class UserProfile {
  private final String userId;
  private final String cohort;

  public UserProfile(String userId, String cohort) {
    if (userId == null || userId.isBlank()) {
      throw new IllegalArgumentException("userId cannot be blank");
    }
    this.userId = userId;
    this.cohort = cohort;
  }

  public String userId() {
    return userId;
  }

  public String cohort() {
    return cohort;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof UserProfile that)) {
      return false;
    }
    return Objects.equals(userId, that.userId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(userId);
  }

  @Override
  public String toString() {
    return "UserProfile{" +
        "userId='" + userId + '\'' +
        ", cohort='" + cohort + '\'' +
        '}';
  }
}
