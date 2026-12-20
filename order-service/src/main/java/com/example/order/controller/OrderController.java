package com.example.order.controller;
import com.example.order.model.Order;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.*;
@RestController @RequestMapping("/api/orders") public class OrderController { private final RestTemplate restTemplate; private static final Map<Long, Order> orders = new HashMap<>(); private static long idCounter = 1; @Value("${USER_SERVICE_URL}") private String userServiceUrl; @Value("${PRODUCT_SERVICE_URL}") private String productServiceUrl; public OrderController(RestTemplate restTemplate){this.restTemplate=restTemplate;} @GetMapping public List<Order> getAllOrders(){ return new ArrayList<>(orders.values()); } @PostMapping public Order createOrder(@RequestBody Order order){ restTemplate.getForObject(userServiceUrl + "/api/users/" + order.getUserId(), Object.class); restTemplate.getForObject(productServiceUrl + "/api/products/" + order.getProductId(), Object.class); order.setId(idCounter++); orders.put(order.getId(), order); return order; } }
