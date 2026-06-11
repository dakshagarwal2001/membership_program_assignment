package com.firstclub.membership.store;

import com.firstclub.membership.domain.MembershipTier;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public interface TierCatalog {
  List<MembershipTier> listTiers();

  Optional<MembershipTier> findById(String tierId);

  default List<MembershipTier> listTiersByRankAsc() {
    return listTiers().stream().sorted(Comparator.comparingInt(MembershipTier::rank)).toList();
  }
}
