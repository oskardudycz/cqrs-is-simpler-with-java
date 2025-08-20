package io.eventdriven.ecommerce.onion._2interfaces;

import io.eventdriven.ecommerce.cleanarchitecture.application.products.ProductService;
import io.eventdriven.ecommerce.onion._1domain.ProductResponse;
import io.eventdriven.ecommerce.onion._1domain.ProductShortInfoResponse;
import io.eventdriven.ecommerce.onion._2interfaces.entities.JpaProduct;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.List;
import java.util.UUID;

public interface JpaProductRepository
  extends PagingAndSortingRepository<JpaProduct, UUID>, CrudRepository<JpaProduct, UUID> {
  ProductResponse findProductResponseById(UUID id);

  @Query("""
SELECT new io.eventdriven.ecommerce.onion._1domain.ProductShortInfoResponse(p.id, p.sku)
FROM JpaProduct p
ORDER BY p.id
""")
  List<ProductShortInfoResponse> findAllShortInfo(Pageable pageable);
}
