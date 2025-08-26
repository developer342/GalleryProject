package kr.co.example.gallery.cart.service;

import kr.co.example.gallery.cart.dto.CartRead;
import kr.co.example.gallery.cart.entity.Cart;

import java.util.List;

public interface CartService {

  List<CartRead> findAll(Integer memberId);

  CartRead find(Integer memberId, Integer itemId);

  void removeAll(Integer memberId);

  void remove(Integer memberId, Integer itemId);

  void save(Cart cart);
}
