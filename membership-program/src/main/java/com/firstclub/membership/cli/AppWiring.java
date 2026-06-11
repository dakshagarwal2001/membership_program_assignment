package com.firstclub.membership.cli;

import com.firstclub.membership.domain.Benefit;
import com.firstclub.membership.domain.MembershipPlan;
import com.firstclub.membership.domain.MembershipTier;
import com.firstclub.membership.domain.Money;
import com.firstclub.membership.domain.PlanDuration;
import com.firstclub.membership.service.CompositeTierEligibilityRule;
import com.firstclub.membership.service.MembershipService;
import com.firstclub.membership.service.TierEvaluator;
import com.firstclub.membership.service.TierEligibilityRule;
import com.firstclub.membership.service.rules.MinOrdersInMonthRule;
import com.firstclub.membership.service.rules.MinSpendInMonthRule;
import com.firstclub.membership.service.rules.RequiredCohortRule;
import com.firstclub.membership.store.InMemoryOrderStatsStore;
import com.firstclub.membership.store.InMemoryPlanCatalog;
import com.firstclub.membership.store.InMemorySubscriptionStore;
import com.firstclub.membership.store.InMemoryTierCatalog;
import com.firstclub.membership.store.InMemoryUserProfileStore;
import com.firstclub.membership.store.OrderStatsStore;
import com.firstclub.membership.store.PlanCatalog;
import com.firstclub.membership.store.SubscriptionStore;
import com.firstclub.membership.store.TierCatalog;
import com.firstclub.membership.store.UserProfileStore;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.YearMonth;
import java.util.List;

public final class AppWiring {
  private final PlanCatalog planCatalog;
  private final TierCatalog tierCatalog;
  private final SubscriptionStore subscriptionStore;
  private final OrderStatsStore orderStatsStore;
  private final UserProfileStore userProfileStore;
  private final MembershipService membershipService;

  public AppWiring(Clock clock) {
    List<MembershipPlan> plans = List.of(
        new MembershipPlan("monthly", "Monthly", PlanDuration.MONTHLY, Money.inr("99")),
        new MembershipPlan("quarterly", "Quarterly", PlanDuration.QUARTERLY, Money.inr("249")),
        new MembershipPlan("yearly", "Yearly", PlanDuration.YEARLY, Money.inr("899"))
    );

    List<MembershipTier> tiers = List.of(
        new MembershipTier(
            "silver",
            "Silver",
            1,
            List.of(
                new Benefit("FREE_DELIVERY", "Free delivery on eligible orders"),
                new Benefit("DISCOUNT", "Extra 2% discount on selected items")
            )
        ),
        new MembershipTier(
            "gold",
            "Gold",
            2,
            List.of(
                new Benefit("FREE_DELIVERY", "Free delivery on eligible orders"),
                new Benefit("DISCOUNT", "Extra 5% discount on selected items"),
                new Benefit("EARLY_ACCESS", "Early access to sales")
            )
        ),
        new MembershipTier(
            "platinum",
            "Platinum",
            3,
            List.of(
                new Benefit("FREE_DELIVERY", "Free delivery on eligible orders"),
                new Benefit("DISCOUNT", "Extra 8% discount on selected items"),
                new Benefit("EARLY_ACCESS", "Early access to sales"),
                new Benefit("PRIORITY_SUPPORT", "Priority support")
            )
        )
    );

    this.planCatalog = new InMemoryPlanCatalog(plans);
    this.tierCatalog = new InMemoryTierCatalog(tiers);
    this.subscriptionStore = new InMemorySubscriptionStore();
    this.orderStatsStore = new InMemoryOrderStatsStore();
    this.userProfileStore = new InMemoryUserProfileStore();

    YearMonth currentMonth = YearMonth.now(clock);

    TierEligibilityRule rule = new CompositeTierEligibilityRule(List.of(
        new MinOrdersInMonthRule(orderStatsStore, currentMonth, "gold", 3),
        new MinSpendInMonthRule(orderStatsStore, currentMonth, "platinum", new BigDecimal("5000")),
        new RequiredCohortRule(userProfileStore, "platinum", "VIP")
    ));

    TierEvaluator tierEvaluator = new TierEvaluator(tierCatalog, rule);
    this.membershipService = new MembershipService(planCatalog, tierCatalog, subscriptionStore, tierEvaluator, clock);
  }

  public MembershipService membershipService() {
    return membershipService;
  }

  public OrderStatsStore orderStatsStore() {
    return orderStatsStore;
  }

  public UserProfileStore userProfileStore() {
    return userProfileStore;
  }
}
