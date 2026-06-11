package com.firstclub.membership.domain;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class MembershipTier {
  private final String tierId;
  private final String displayName;
  private final int rank;
  private final List<Benefit> benefits;

  public MembershipTier(String tierId, String displayName, int rank, List<Benefit> benefits) {
    if (tierId == null || tierId.isBlank()) {
      throw new IllegalArgumentException("tierId cannot be blank");
    }
    if (displayName == null || displayName.isBlank()) {
      throw new IllegalArgumentException("displayName cannot be blank");
    }
    if (rank <= 0) {
      throw new IllegalArgumentException("rank must be positive");
    }
    if (benefits == null) {
      throw new IllegalArgumentException("benefits cannot be null");
    }
    this.tierId = tierId;
    this.displayName = displayName;
    this.rank = rank;
    this.benefits = List.copyOf(benefits);
  }

  public String tierId() {
    return tierId;
  }

  public String displayName() {
    return displayName;
  }

  public int rank() {
    return rank;
  }

  public List<Benefit> benefits() {
    return Collections.unmodifiableList(benefits);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof MembershipTier that)) {
      return false;
    }
    return Objects.equals(tierId, that.tierId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(tierId);
  }

  @Override
  public String toString() {
    return tierId + " (" + displayName + ")" + " rank=" + rank + " benefits=" + benefits;
  }
}
