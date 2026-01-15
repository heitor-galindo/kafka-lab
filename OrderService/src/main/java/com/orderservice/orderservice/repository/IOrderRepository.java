package com.orderservice.orderservice.repository;

import com.orderservice.orderservice.entities.Orders;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IOrderRepository extends CrudRepository<Orders, Long> {}
