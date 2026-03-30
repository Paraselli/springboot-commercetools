
package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class CartService {

 public String createCart() {
  return "Cart created via commercetools";
 }

 public String addItem() {
  return "Item added via commercetools";
 }
}
