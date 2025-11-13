package com.example.service;

import com.example.dao.ItemDAO;
import com.example.model.Item;

import java.util.List;
import java.util.Optional;

public class ItemService {
    
    private final ItemDAO itemDAO;
    
    public ItemService() {
        this.itemDAO = new ItemDAO();
    }
    
    public Item createItem(Item item) {
        return itemDAO.save(item);
    }
    
    public Optional<Item> getItemById(Long id) {
        return itemDAO.findById(id);
    }
    
    public List<Item> getAllItems(int page, int size) {
        return itemDAO.findAll(page, size);
    }
    
    public List<Item> getItemsByCategoryId(Long categoryId, int page, int size) {
        return itemDAO.findByCategoryId(categoryId, page, size);
    }
    
    public long countItems() {
        return itemDAO.count();
    }

    public long countItemsByCategoryId(Long categoryId) {
        return itemDAO.countByCategoryId(categoryId);
    }
    
    public Item updateItem(Long id, Item item) {
        if (!itemDAO.existsById(id)) {
            throw new RuntimeException("Item not found with id: " + id);
        }
        item.setId(id);
        return itemDAO.update(item);
    }
    
    public void deleteItem(Long id) {
        if (!itemDAO.existsById(id)) {
            throw new RuntimeException("Item not found with id: " + id);
        }
        itemDAO.delete(id);
    }
}
