package lk.ijse.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class CreateOrderDTO {
    private Long customerId;
    private List<OrderItemDTO> items;
}