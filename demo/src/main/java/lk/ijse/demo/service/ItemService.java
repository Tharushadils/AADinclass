package lk.ijse.demo.service;

import lk.ijse.demo.dto.ItemDTO;

import java.util.List;

public interface ItemService {
    void saveItem(ItemDTO itemDTO);
    List<ItemDTO> getAllItems();
    ItemDTO getItemById(Long id);
    ItemDTO updateItem(ItemDTO itemDTO);
    List<ItemDTO> filterItemsByName(String name);
}
