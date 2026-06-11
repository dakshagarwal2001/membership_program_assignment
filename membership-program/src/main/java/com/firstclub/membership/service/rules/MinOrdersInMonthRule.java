package com.firstclub.membership.service.rules;

import com.firstclub.membership.domain.MembershipTier;
import com.firstclub.membership.domain.MonthlyOrderStats;
import com.firstclub.membership.service.TierEligibilityRule;
import com.firstclub.membership.store.OrderStatsStore;

import java.time.YearMonth;

public final class MinOrdersInMonthRule implements TierEligibilityRule {
  private final OrderStatsStore orderStatsStore;
  private final YearMonth month;
  private final String tierId;
  private final int minOrders;

  public MinOrdersInMonthRule(OrderStatsStore orderStatsStore, YearMonth month, String tierId, int minOrders) {
    if (orderStatsStore == null) {
      throw new IllegalArgumentException("orderStatsStore cannot be null");
    }
    if (month == null) {
      throw new IllegalArgumentException("month cannot be null");
    }
    if (tierId == null || tierId.isBlank()) {
      throw new IllegalArgumentException("tierId cannot be blank");
    }
    if (minOrders < 0) {
      throw new IllegalArgumentException("minOrders cannot be negative");
    }
    this.orderStatsStore = orderStatsStore;
    this.month = month;
    this.tierId = tierId;
    this.minOrders = minOrders;
  }

  @Override
  public boolean isEligible(String userId, MembershipTier tier) {
    if (!tierId.equals(tier.tierId())) {
      return true;
    }
    MonthlyOrderStats stats = orderStatsStore.get(userId, month).orElse(null);
    if (stats == null) {
      return false;
    }
    return stats.orderCount() >= minOrders;
  }
}
