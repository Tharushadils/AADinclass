package lk.ijse.demo.controller;

import lk.ijse.demo.constant.CommonResponse;
import lk.ijse.demo.dto.OrderDTO;
import lk.ijse.demo.service.OrderService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static lk.ijse.demo.constant.ResponseMessage.SUCCESS;
import static lk.ijse.demo.constant.ResponseStatusCode.OPERATION_SUCCESS;

@RestController
@RequestMapping(value = "v1/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getAllOrders() {
        List<OrderDTO> orders = orderService.getAllOrders();
        return new CommonResponse(OPERATION_SUCCESS, orders, SUCCESS);
    }
}