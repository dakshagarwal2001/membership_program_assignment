package com.firstclub.membership.store;

import com.firstclub.membership.domain.MembershipTier;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryTierCatalog implements TierCatalog {
  private final Map<String, MembershipTier> byId;

  public InMemoryTierCatalog(List<MembershipTier> tiers) {
    if (tiers == null) {
      throw new IllegalArgumentException("tiers cannot be null");
    }
    Map<String, MembershipTier> tmp = new ConcurrentHashMap<>();
    for (MembershipTier tier : tiers) {
      tmp.put(tier.tierId(), tier);
    }
    this.byId = tmp;
  }

  @Override
  public List<MembershipTier> listTiers() {
    return byId.values().stream().toList();
  }

  @Override
  public Optional<MembershipTier> findById(String tierId) {
    return Optional.ofNullable(byId.get(tierId));
  }
}
