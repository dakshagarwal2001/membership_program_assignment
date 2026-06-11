package com.firstclub.membership.store;

import com.firstclub.membership.domain.MonthlyOrderStats;

import java.time.YearMonth;
import java.util.Optional;

public interface OrderStatsStore {
  Optional<MonthlyOrderStats> get(String userId, YearMonth month);

  MonthlyOrderStats upsert(String userId, MonthlyOrderStats stats);
}
