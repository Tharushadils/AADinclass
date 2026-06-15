package lk.ijse.demo.controller;

import lk.ijse.demo.constant.CommonResponse;
import lk.ijse.demo.dto.ItemDTO;
import lk.ijse.demo.service.ItemService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static lk.ijse.demo.constant.ResponseMessage.SUCCESS;
import static lk.ijse.demo.constant.ResponseStatusCode.OPERATION_SUCCESS;

@RestController
@RequestMapping(value = "v1/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse saveItem(@RequestBody ItemDTO itemDTO) {
        itemService.saveItem(itemDTO);
        return new CommonResponse(
                OPERATION_SUCCESS,
                "Item saved successfully"
        );
    }

    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getAllItems() {
        List<ItemDTO> items = itemService.getAllItems();
        return new CommonResponse(
                OPERATION_SUCCESS,
                items,
                SUCCESS
        );
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse searchItem(@PathVariable Long id) {
        ItemDTO item = itemService.getItemById(id);
        return new CommonResponse(
                OPERATION_SUCCESS,
                item,
                SUCCESS
        );
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateItem(@RequestBody ItemDTO itemDTO) {
        ItemDTO updatedItem = itemService.updateItem(itemDTO);
        return new CommonResponse(
                OPERATION_SUCCESS,
                updatedItem,
                SUCCESS
        );
    }

    @GetMapping(value = "/filter", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse filterItems(@RequestParam(value = "name") String name) {
        List<ItemDTO> items = itemService.filterItemsByName(name);
        return new CommonResponse(
                OPERATION_SUCCESS,
                items,
                SUCCESS
        );
    }
}