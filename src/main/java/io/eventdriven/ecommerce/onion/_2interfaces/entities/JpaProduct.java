package io.eventdriven.ecommerce.onion._2interfaces.entities;

import io.eventdriven.ecommerce.onion._1domain.ProductResponse;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "products")
public class JpaProduct {
  @Id
  private UUID id;

  @Column(nullable = false)
  private String sku;

  @Column
  private String name;


  @Column
  private String description;

  public JpaProduct(
    UUID id,
    String sku,
    String name,
    String description
  ) {
    this.id = id;
    this.sku = sku;
    this.name = name;
    this.description = description;
  }

  public JpaProduct() {

  }

  public UUID getId() {
    return id;
  }

  public String getSku() {
    return sku;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public ProductResponse productResponse() {
    return new ProductResponse(this.id, this.sku, this.name, this.description);
  }
}
