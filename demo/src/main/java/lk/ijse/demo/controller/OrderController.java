package lk.ijse.demo.controller;

import lk.ijse.demo.constant.CommonResponse;
import lk.ijse.demo.dto.CreateOrderDTO; // Make sure to import your input DTO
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

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse placeOrder(@RequestBody CreateOrderDTO createOrderDTO) {
        orderService.placeOrder(createOrderDTO);
        return new CommonResponse(OPERATION_SUCCESS, null, "Order placed successfully");
    }

    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getAllOrders() {
        List<OrderDTO> orders = orderService.getAllOrders();
        return new CommonResponse(OPERATION_SUCCESS, orders, SUCCESS);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getOrderById(@PathVariable Long id) {
        OrderDTO order = orderService.getOrderById(id);
        return new CommonResponse(OPERATION_SUCCESS, order, SUCCESS);
    }


    @GetMapping(value = "/filter", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse filterOrdersByCustomerName(@RequestParam String customerName) {
        List<OrderDTO> orders = orderService.filterOrdersByCustomerName(customerName);
        return new CommonResponse(OPERATION_SUCCESS, orders, SUCCESS);
    }


    @GetMapping(value = "/customer/{customerId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getOrdersByCustomerId(@PathVariable Long customerId) {
        List<OrderDTO> orders = orderService.getOrdersByCustomerId(customerId);
        return new CommonResponse(OPERATION_SUCCESS, orders, SUCCESS);
    }
}