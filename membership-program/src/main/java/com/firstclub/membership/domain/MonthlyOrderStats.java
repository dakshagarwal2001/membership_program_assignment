package com.firstclub.membership.domain;

import java.math.BigDecimal;
import java.time.YearMonth;

public final class MonthlyOrderStats {
  private final YearMonth month;
  private final int orderCount;
  private final BigDecimal totalOrderValue;

  public MonthlyOrderStats(YearMonth month, int orderCount, BigDecimal totalOrderValue) {
    if (month == null) {
      throw new IllegalArgumentException("month cannot be null");
    }
    if (orderCount < 0) {
      throw new IllegalArgumentException("orderCount cannot be negative");
    }
    if (totalOrderValue == null) {
      throw new IllegalArgumentException("totalOrderValue cannot be null");
    }
    if (totalOrderValue.signum() < 0) {
      throw new IllegalArgumentException("totalOrderValue cannot be negative");
    }
    this.month = month;
    this.orderCount = orderCount;
    this.totalOrderValue = totalOrderValue;
  }

  public YearMonth month() {
    return month;
  }

  public int orderCount() {
    return orderCount;
  }

  public BigDecimal totalOrderValue() {
    return totalOrderValue;
  }

  @Override
  public String toString() {
    return "MonthlyOrderStats{" +
        "month=" + month +
        ", orderCount=" + orderCount +
        ", totalOrderValue=" + totalOrderValue +
        '}';
  }
}
