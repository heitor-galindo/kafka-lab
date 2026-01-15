package com.orderservice.orderservice.controller;

import com.orderservice.orderservice.configuration.OrderEvent;
import com.orderservice.orderservice.entities.Orders;
import com.orderservice.orderservice.repository.IOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

  @Autowired private IOrderRepository orderRepository;
  @Autowired private KafkaTemplate<String, OrderEvent> kafkaTemplate;
  private static final String TOPIC = "order-events";

  @PostMapping("/addOrder")
  public Orders createOrder(@RequestBody Orders orders) {
    orders.setStatus("CREATED");
    Orders savedOrders = orderRepository.save(orders);

    OrderEvent event =
        new OrderEvent(
            savedOrders.getIdOrder(), savedOrders.getIdProduct(), savedOrders.getQuantity());
    kafkaTemplate.send(TOPIC, event);
    return savedOrders;
  }
}
