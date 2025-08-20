package io.eventdriven.ecommerce.onion._1domain;

import jakarta.annotation.Nullable;

public record RegisterProductRequest(
  String sku,
  String name,
  @Nullable String description
) {
}
