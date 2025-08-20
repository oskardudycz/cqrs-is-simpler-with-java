package io.eventdriven.ecommerce.onion._4infrastructure;

import io.eventdriven.ecommerce.onion._3application.ProductService;
import io.eventdriven.ecommerce.onion._1domain.ProductResponse;
import io.eventdriven.ecommerce.onion._1domain.ProductShortInfoResponse;
import io.eventdriven.ecommerce.onion._1domain.RegisterProductRequest;
import io.eventdriven.ecommerce.onion._1domain.UpdateProductRequest;
import io.eventdriven.ecommerce.onion._2interfaces.JpaProductRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.UUID;

@Validated
@RestController
@RequestMapping("api/products")
public class ProductController {
  private final ProductService productService;
  private final JpaProductRepository jpaProductRepository;

  public ProductController(
    ProductService productService,
    JpaProductRepository jpaProductRepository
  ) {
    this.productService = productService;
    this.jpaProductRepository = jpaProductRepository;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  ResponseEntity<ProductResponse> register(
    @Valid @RequestBody RegisterProductRequest request
  ) throws URISyntaxException {

    var result = productService.register(request);

    return ResponseEntity
      .created(new URI("api/products/%s".formatted(result.productId())))
      .body(result);
  }

  @PostMapping("{id}")
  ResponseEntity<ProductResponse> update(
    @PathVariable UUID id,
    @RequestBody UpdateProductRequest request
  ) {
    var result = productService.update(id, request);

    return ResponseEntity
      .ok(result);
  }


  @GetMapping("{id}")
  ResponseEntity<ProductResponse> getById(
    @PathVariable UUID id
  ) {
    ProductResponse productResponse = jpaProductRepository.findProductResponseById(id);

    return ResponseEntity.ok(productResponse);
  }

  @GetMapping
  ResponseEntity<List<ProductShortInfoResponse>> get(
    @RequestParam int pageNumber,
    @RequestParam int pageSize
  ) {
    Pageable pageable = PageRequest.of(pageNumber, pageSize);
    var shortInfoProducts = jpaProductRepository.findAllShortInfo(pageable);

    return ResponseEntity.ok(shortInfoProducts);
  }
}
