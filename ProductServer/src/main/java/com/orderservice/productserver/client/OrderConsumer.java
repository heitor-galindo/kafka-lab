package com.orderservice.productserver.client;

import com.orderservice.productserver.configuration.OrderEvent;
import com.orderservice.productserver.entities.Product;
import com.orderservice.productserver.repository.IProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer {
  @Autowired private IProductRepository productRepository;

  @Transactional
  @KafkaListener(topics = "order-events", groupId = "stock-group")
  public void consumeOrder(OrderEvent event) {

    Product product = productRepository.findById(event.getProductId()).orElse(null);
    if (product == null) {
      System.out.println("Product with id " + event.getProductId() + " not found!");
      return;
    }

    int oldStock = product.getStock();
    product.setStock(oldStock - event.getQuantity());
    Product updatedProduct = productRepository.save(product);

    System.out.println(
        "Updated product "
            + updatedProduct.getName()
            + " from "
            + oldStock
            + " to "
            + updatedProduct.getStock());
  }
}
