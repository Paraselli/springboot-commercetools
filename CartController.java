
package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import com.example.demo.service.CartService;

@RestController
@RequestMapping("/api/cart")
public class CartController {

 private final CartService service;

 public CartController(CartService service) {
  this.service = service;
 }

 @PostMapping("/create")
 public String createCart() {
  return service.createCart();
 }

 @PostMapping("/add")
 public String addItem() {
  return service.addItem();
 }
}
