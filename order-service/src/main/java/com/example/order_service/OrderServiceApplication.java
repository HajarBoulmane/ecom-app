package com.example.order_service;

import com.example.order_service.entities.Order;
import com.example.order_service.entities.ProductItem;
import com.example.order_service.enums.OrderState;
import com.example.order_service.repository.OrderRepository;
import com.example.order_service.repository.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@SpringBootApplication
@EnableFeignClients
public class OrderServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(OrderRepository orderRepository, ProductItemRepository productItemRepository) {
        return args -> {
            List<String> productIds = List.of("P01", "P02", "P03");
            Random random = new Random();
            for (int i = 0; i < 5; i++) {
                Order order = orderRepository.save(Order.builder()
                        .id(UUID.randomUUID().toString())
                        .date(LocalDate.now())
                        .state(OrderState.PENDING)
                        .build());
                for (String productId : productIds) {
                    productItemRepository.save(ProductItem.builder()
                            .productId(productId)
                            .price(1000 + Math.random() * 6000)
                            .quantity(1 + random.nextInt(20))
                            .order(order)
                            .build());
                }
            }
        };
    }
}
