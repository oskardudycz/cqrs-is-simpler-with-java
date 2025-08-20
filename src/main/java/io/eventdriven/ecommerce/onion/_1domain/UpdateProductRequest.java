package io.eventdriven.ecommerce.onion._1domain;

import jakarta.annotation.Nullable;

public record UpdateProductRequest(
  String name,
  @Nullable String description
) {
}
