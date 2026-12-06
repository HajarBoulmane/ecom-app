package com.example.order_service.web;

import com.example.order_service.entities.Order;
import com.example.order_service.feign.InventoryRestClient;
import com.example.order_service.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class OrderRestController {
    private final OrderRepository orderRepository;
    private final InventoryRestClient inventoryRestClient;

    public OrderRestController(OrderRepository orderRepository, InventoryRestClient inventoryRestClient) {
        this.orderRepository = orderRepository;
        this.inventoryRestClient = inventoryRestClient;
    }

    @GetMapping("/orders")
    public List<Order> findAllOrders() {
        List<Order> allOrders = orderRepository.findAll();
        allOrders.forEach(this::fillProducts);
        return allOrders;
    }

    @GetMapping("/orders/{id}")
    public Order findOrderById(@PathVariable("id") String id) {
        Order order = orderRepository.findById(id).get();
        fillProducts(order);
        return order;
    }

    private void fillProducts(Order order) {
        order.getProductItems().forEach(pi ->
                pi.setProduct(inventoryRestClient.findProductById(pi.getProductId())));
    }
}
