package com.firstclub.membership.domain;

import java.util.Objects;

public final class Benefit {
  private final String code;
  private final String description;

  public Benefit(String code, String description) {
    if (code == null || code.isBlank()) {
      throw new IllegalArgumentException("code cannot be blank");
    }
    if (description == null || description.isBlank()) {
      throw new IllegalArgumentException("description cannot be blank");
    }
    this.code = code;
    this.description = description;
  }

  public String code() {
    return code;
  }

  public String description() {
    return description;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof Benefit benefit)) {
      return false;
    }
    return Objects.equals(code, benefit.code);
  }

  @Override
  public int hashCode() {
    return Objects.hash(code);
  }

  @Override
  public String toString() {
    return code + ": " + description;
  }
}
