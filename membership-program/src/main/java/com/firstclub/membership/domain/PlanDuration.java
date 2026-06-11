package com.firstclub.membership.domain;

import java.time.Period;

public enum PlanDuration {
  MONTHLY(Period.ofMonths(1)),
  QUARTERLY(Period.ofMonths(3)),
  YEARLY(Period.ofYears(1));

  private final Period period;

  PlanDuration(Period period) {
    this.period = period;
  }

  public Period period() {
    return period;
  }
}
