package io.eventdriven.ecommerce.onion._1domain;

import jakarta.annotation.Nullable;

import java.util.UUID;

public record ProductResponse(
  UUID productId,
  String sku,
  String name,
  @Nullable
  String description
) {

}
