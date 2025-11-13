package com.example.service;

import com.example.model.Item;
import com.example.repository.ItemRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ItemService {

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public Page<Item> getAllItems(int page, int size) {
        return itemRepository.findAll(PageRequest.of(page, size));
    }

    public Item getItemById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found with id: " + id));
    }

    public Page<Item> getItemsByCategoryId(Long categoryId, int page, int size) {
        return itemRepository.findByCategoryId(categoryId, PageRequest.of(page, size));
    }

    public long countItemsByCategoryId(Long categoryId) {
        return itemRepository.countByCategoryId(categoryId);
    }

    public Item createItem(Item item) {
        return itemRepository.save(item);
    }

    public Item updateItem(Long id, Item item) {
        Item existing = getItemById(id);
        existing.setSku(item.getSku());
        existing.setName(item.getName());
        existing.setDescription(item.getDescription());
        existing.setPrice(item.getPrice());
        existing.setStock(item.getStock());
        existing.setCategory(item.getCategory());
        return itemRepository.save(existing);
    }

    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }

    public long countItems() {
        return itemRepository.count();
    }
}