package lk.ijse.demo.service;

import lk.ijse.demo.dto.CreateOrderDTO;
import lk.ijse.demo.dto.OrderDTO;

import java.util.List;

public interface OrderService {
    void placeOrder(CreateOrderDTO createOrderDTO);

    List<OrderDTO> getAllOrders();

    OrderDTO getOrderById(Long id);

    List<OrderDTO> filterOrdersByCustomerName(String customerName);

    List<OrderDTO> getOrdersByCustomerId(Long customerId);
}
