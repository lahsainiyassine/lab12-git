package com.example.product.controller;
import com.example.product.model.Product;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/products") public class ProductController { private static final Map<Long, Product> products = new HashMap<>(); private static long idCounter = 1; @GetMapping public List<Product> getAllProducts(){ return new ArrayList<>(products.values()); } @GetMapping("/{id}") public Product getProductById(@PathVariable Long id){ Product p = products.get(id); if(p==null) throw new RuntimeException("Product not found"); return p; } @PostMapping public Product createProduct(@RequestBody Product p){ p.setId(idCounter++); products.put(p.getId(), p); return p; } }
