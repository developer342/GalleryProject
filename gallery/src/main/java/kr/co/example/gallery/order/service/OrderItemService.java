package kr.co.example.gallery.order.service;

import kr.co.example.gallery.item.entity.Item;
import kr.co.example.gallery.order.entity.OrderItem;

import java.util.List;

public interface OrderItemService {

  List<OrderItem> findAll(Integer orderId);

  void saveAll(List<OrderItem> orderItems);
}
