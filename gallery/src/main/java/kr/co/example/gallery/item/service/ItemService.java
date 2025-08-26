package kr.co.example.gallery.item.service;

import kr.co.example.gallery.item.dto.ItemRead;


import java.util.List;

public interface ItemService {

  List<ItemRead> findAll();

  List<ItemRead> findAll(List<Integer> ids);
}
