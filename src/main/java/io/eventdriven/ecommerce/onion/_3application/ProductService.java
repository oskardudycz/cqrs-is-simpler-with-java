package io.eventdriven.ecommerce.onion._3application;

import io.eventdriven.ecommerce.onion._1domain.ProductResponse;
import io.eventdriven.ecommerce.onion._1domain.RegisterProductRequest;
import io.eventdriven.ecommerce.onion._1domain.UpdateProductRequest;
import io.eventdriven.ecommerce.onion._2interfaces.JpaProductRepository;
import io.eventdriven.ecommerce.onion._2interfaces.entities.JpaProduct;
import jakarta.persistence.Transient;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ProductService {
  private final JpaProductRepository jpaProductRepository;

  public ProductService(
    JpaProductRepository jpaProductRepository
  ) {
    this.jpaProductRepository = jpaProductRepository;
  }


  public ProductResponse register(RegisterProductRequest registerProductRequest) {
    var productId = UUID.randomUUID();
    var productExists = jpaProductRepository.existsById(productId);

    if (productExists) {
      throw new RuntimeException(
        "Product with id '%s%' already exists"
          .formatted(productId));
    }

    return jpaProductRepository.save(
      new JpaProduct(
        productId,
        registerProductRequest.sku(),
        registerProductRequest.name(),
        registerProductRequest.description()))
      .productResponse();
  }

  @Transient
  public ProductResponse update(UUID id, UpdateProductRequest update) {
    JpaProduct jpaProduct = jpaProductRepository.findById(id)
      .orElseThrow(() -> new RuntimeException(
        "Product with id '%s%' does not exist"
          .formatted(id)));

    jpaProduct.setName(update.name());
    jpaProduct.setDescription(update.description());
    return jpaProduct.productResponse();
  }

}
