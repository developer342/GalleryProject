package kr.co.example.gallery.order.service;

import kr.co.example.gallery.order.dto.OrderRead;
import kr.co.example.gallery.order.dto.OrderRequest;
import kr.co.example.gallery.order.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface OrderService {

  Page<OrderRead> findAll(Integer memberId, Pageable pageable);

//  List<OrderRead> findAll(Integer memberId);

  OrderRead find(Integer id, Integer memberId);

  void order(OrderRequest orderReq, Integer memberId);
}
