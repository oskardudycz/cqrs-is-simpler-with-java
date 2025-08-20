package io.eventdriven.ecommerce.onion._1domain;

import java.util.UUID;

public record ProductShortInfoResponse(
  ProductId productId,
  SKU sku
) {

  public ProductShortInfoResponse(UUID productId, String sku) {
    this(new ProductId(productId), new SKU(sku));
  }
}
