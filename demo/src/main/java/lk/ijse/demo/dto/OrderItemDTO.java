package lk.ijse.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDTO {
    private Long itemId;
    private Integer quantity;
    private Double unitPrice;
    private ItemDTO item;
}