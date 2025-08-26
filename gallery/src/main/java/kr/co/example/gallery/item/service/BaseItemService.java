package kr.co.example.gallery.item.service;

import kr.co.example.gallery.item.dto.ItemRead;
import kr.co.example.gallery.item.entity.Item;
import kr.co.example.gallery.item.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BaseItemService implements ItemService {

  private final ItemRepository itemRepository;

  @Override
  public List<ItemRead> findAll() {
    return itemRepository.findAll()
            .stream()
            .map(Item::toRead)
            .toList();
  }


  @Override
  public List<ItemRead> findAll(List<Integer> ids) {
    return itemRepository.findAllByIdIn(ids)
            .stream()
            .map(Item::toRead)
            .toList();
  }
}
