package com.firstclub.membership.cli;

import com.firstclub.membership.domain.MembershipSubscription;
import com.firstclub.membership.domain.MonthlyOrderStats;
import com.firstclub.membership.domain.UserProfile;
import com.firstclub.membership.service.MembershipService;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.YearMonth;

public final class Main {
  public static void main(String[] args) {
    if (args.length == 0) {
      printUsage();
      return;
    }

    AppWiring app = new AppWiring(Clock.systemUTC());
    MembershipService membershipService = app.membershipService();

    String cmd = args[0];
    try {
      switch (cmd) {
        case "plans" -> membershipService.listPlans().forEach(System.out::println);
        case "tiers" -> membershipService.listTiers().forEach(System.out::println);
        case "subscribe" -> {
          requireArgs(args, 4);
          MembershipSubscription sub = membershipService.subscribe(args[1], args[2], args[3]);
          System.out.println(sub);
        }
        case "status" -> {
          requireArgs(args, 2);
          MembershipSubscription sub = membershipService.getCurrentSubscription(args[1]);
          System.out.println(sub == null ? "NO_SUBSCRIPTION" : sub);
        }
        case "cancel" -> {
          requireArgs(args, 2);
          System.out.println(membershipService.cancel(args[1]));
        }
        case "change-tier" -> {
          requireArgs(args, 3);
          System.out.println(membershipService.upgradeOrDowngradeTier(args[1], args[2]));
        }
        case "set-cohort" -> {
          requireArgs(args, 3);
          UserProfile profile = new UserProfile(args[1], args[2]);
          app.userProfileStore().upsert(profile);
          System.out.println(profile);
        }
        case "set-stats" -> {
          requireArgs(args, 4);
          String userId = args[1];
          int orderCount = Integer.parseInt(args[2]);
          BigDecimal totalOrderValue = new BigDecimal(args[3]);
          MonthlyOrderStats stats = new MonthlyOrderStats(YearMonth.now(Clock.systemUTC()), orderCount, totalOrderValue);
          app.orderStatsStore().upsert(userId, stats);
          System.out.println(stats);
        }
        case "refresh-tier" -> {
          requireArgs(args, 2);
          System.out.println(membershipService.refreshTierByCriteria(args[1]));
        }
        default -> printUsage();
      }
    } catch (Exception e) {
      System.err.println("ERROR: " + e.getMessage());
      e.printStackTrace(System.err);
      System.exit(1);
    }
  }

  private static void requireArgs(String[] args, int expected) {
    if (args.length != expected) {
      throw new IllegalArgumentException("Expected " + (expected - 1) + " args, got " + (args.length - 1));
    }
  }

  private static void printUsage() {
    System.out.println("Usage:");
    System.out.println("  plans");
    System.out.println("  tiers");
    System.out.println("  subscribe <userId> <planId> <tierId>");
    System.out.println("  status <userId>");
    System.out.println("  cancel <userId>");
    System.out.println("  change-tier <userId> <newTierId>");
    System.out.println("  set-cohort <userId> <cohort>");
    System.out.println("  set-stats <userId> <orderCount> <totalOrderValue>");
    System.out.println("  refresh-tier <userId>");
  }
}
