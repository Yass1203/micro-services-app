package org.example.billingservice.repository;

import org.example.billingservice.entities.ProductItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RestResource;
import java.util.*;


public interface ProductItemRepository extends JpaRepository<ProductItem, Long> {
    @RestResource(path="/byProductItem")
    List<ProductItem> findProductItemById(@Param("productItemId") long productItem);
}
