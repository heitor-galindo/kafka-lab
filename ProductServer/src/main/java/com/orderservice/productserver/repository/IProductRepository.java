package com.orderservice.productserver.repository;

import com.orderservice.productserver.entities.Product;
import org.springframework.data.repository.CrudRepository;

public interface IProductRepository extends CrudRepository<Product, Long> {}
