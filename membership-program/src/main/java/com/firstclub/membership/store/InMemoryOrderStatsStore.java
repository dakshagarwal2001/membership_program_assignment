package com.firstclub.membership.store;

import com.firstclub.membership.domain.MonthlyOrderStats;

import java.time.YearMonth;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryOrderStatsStore implements OrderStatsStore {
  private record Key(String userId, YearMonth month) {}

  private final ConcurrentHashMap<Key, MonthlyOrderStats> map = new ConcurrentHashMap<>();

  @Override
  public Optional<MonthlyOrderStats> get(String userId, YearMonth month) {
    return Optional.ofNullable(map.get(new Key(userId, month)));
  }

  @Override
  public MonthlyOrderStats upsert(String userId, MonthlyOrderStats stats) {
    map.put(new Key(userId, stats.month()), stats);
    return stats;
  }
}
