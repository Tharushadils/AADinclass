package lk.ijse.demo.service.impl;

import lk.ijse.demo.dto.ItemDTO;
import lk.ijse.demo.entity.Item;
import lk.ijse.demo.repository.ItemRepository;
import lk.ijse.demo.service.ItemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    public ItemServiceImpl(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public void saveItem(ItemDTO dto) {
        log.info("Saving item");
        try {
            Item item = new Item();
            item.setItemName(dto.getItemName());
            item.setItemPrice(dto.getItemPrice());
            item.setItemQuantity(dto.getItemQuantity());
            itemRepository.save(item);
        } catch (Exception e) {
            log.error("Error saving item: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public List<ItemDTO> getAllItems() {
        log.info("Getting all items");
        List<ItemDTO> list = new ArrayList<>();
        try {
            List<Item> items = itemRepository.findAll();
            for (Item i : items) {
                ItemDTO dto = new ItemDTO();
                dto.setId(i.getItemId());
                dto.setItemName(i.getItemName());
                dto.setItemPrice(i.getItemPrice());
                dto.setItemQuantity(i.getItemQuantity());
                list.add(dto);
            }
        } catch (Exception e) {
            log.error("Error getting items: {}", e.getMessage());
        }
        return list;
    }

    @Override
    public ItemDTO getItemById(Long id) {
        log.info("Getting item by id: {}", id);
        try {
            Optional<Item> optional = itemRepository.findById(id);
            if (optional.isEmpty()) throw new RuntimeException("Item not found");
            Item i = optional.get();
            ItemDTO dto = new ItemDTO();
            dto.setId(i.getItemId());
            dto.setItemName(i.getItemName());
            dto.setItemPrice(i.getItemPrice());
            dto.setItemQuantity(i.getItemQuantity());
            return dto;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ItemDTO updateItem(ItemDTO dto) {
        log.info("Updating item {}", dto);
        try {
            Optional<Item> optional = itemRepository.findById(dto.getId());
            if (optional.isEmpty()) throw new RuntimeException("Item not found");
            Item i = optional.get();
            i.setItemName(dto.getItemName());
            i.setItemPrice(dto.getItemPrice());
            i.setItemQuantity(dto.getItemQuantity());
            itemRepository.save(i);
            return dto;
        } catch (Exception e) {
            log.error("Error updating item: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public List<ItemDTO> filterItemsByName(String name) {
        log.info("Filtering items by name: {}", name);
        List<ItemDTO> list = new ArrayList<>();
        try {
            List<Item> items = itemRepository.findByItemNameContainingIgnoreCase(name);
            for (Item i : items) {
                ItemDTO dto = new ItemDTO();
                dto.setId(i.getItemId());
                dto.setItemName(i.getItemName());
                dto.setItemPrice(i.getItemPrice());
                dto.setItemQuantity(i.getItemQuantity());
                list.add(dto);
            }
        } catch (Exception e) {
            log.error("Error filtering items: {}", e.getMessage());
        }
        return list;
    }
}