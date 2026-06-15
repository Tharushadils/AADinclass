package lk.ijse.demo.service.impl;

import jakarta.transaction.Transactional;
import lk.ijse.demo.dto.CustomerDTO;
import lk.ijse.demo.dto.CreateOrderDTO;
import lk.ijse.demo.dto.ItemDTO;
import lk.ijse.demo.dto.OrderDTO;
import lk.ijse.demo.dto.OrderItemDTO;
import lk.ijse.demo.entity.Customer;
import lk.ijse.demo.entity.Item;
import lk.ijse.demo.entity.Order;
import lk.ijse.demo.entity.OrderItem;
import lk.ijse.demo.repository.CustomerRepository;
import lk.ijse.demo.repository.ItemRepository;
import lk.ijse.demo.repository.OrderRepository;
import lk.ijse.demo.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ItemRepository itemRepository;

    public OrderServiceImpl(OrderRepository orderRepository,
                            CustomerRepository customerRepository,
                            ItemRepository itemRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.itemRepository = itemRepository;
    }

    @Override
    @Transactional
    public void placeOrder(CreateOrderDTO createOrderDTO) {
        log.info("Placing order");

        try {
            Optional<Customer> optionalCustomer =
                    customerRepository.findById(createOrderDTO.getCustomerId());

            if (optionalCustomer.isEmpty()) {
                throw new RuntimeException("Customer not found");
            }

            Customer customer = optionalCustomer.get();

            Order order = new Order();
            order.setCustomer(customer);
            order.setOrderDate(LocalDateTime.now());

            List<OrderItem> orderItemList = new ArrayList<>();

            for (OrderItemDTO dto : createOrderDTO.getItems()) {

                Optional<Item> optionalItem =
                        itemRepository.findById(dto.getItemId());

                if (optionalItem.isEmpty()) {
                    throw new RuntimeException("Item not found");
                }

                Item item = optionalItem.get();

                item.setItemQuantity(
                        item.getItemQuantity() - dto.getQuantity()
                );

                itemRepository.save(item);

                OrderItem orderItem = new OrderItem();
                orderItem.setOrder(order);
                orderItem.setItem(item);
                orderItem.setQuantity(dto.getQuantity());
                orderItem.setUnitPrice(item.getItemPrice());

                orderItemList.add(orderItem);
            }

            order.setOrderItems(orderItemList);
            orderRepository.save(order);

            log.info("Order placed successfully");

        } catch (Exception e) {
            log.error("Error placing order: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<OrderDTO> getAllOrders() {
        log.info("Getting all orders");

        List<OrderDTO> dtoList = new ArrayList<>();

        try {
            List<Order> orders = orderRepository.findAll();

            for (Order order : orders) {
                dtoList.add(mapToOrderDTO(order));
            }

        } catch (Exception e) {
            log.error("Error getting orders: {}", e.getMessage());
        }

        return dtoList;
    }

    @Override
    public OrderDTO getOrderById(Long id) {
        log.info("Getting order by id: {}", id);

        try {
            Optional<Order> optionalOrder = orderRepository.findById(id);

            if (optionalOrder.isEmpty()) {
                throw new RuntimeException("Order not found " + id);
            }

            return mapToOrderDTO(optionalOrder.get());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<OrderDTO> filterOrdersByCustomerName(String customerName) {
        log.info("Filtering orders by customer name: {}", customerName);

        List<OrderDTO> dtoList = new ArrayList<>();

        try {
            List<Order> orders =
                    orderRepository.findByCustomer_NameContainingIgnoreCase(customerName);

            for (Order order : orders) {
                dtoList.add(mapToOrderDTO(order));
            }

        } catch (Exception e) {
            log.error("Error filtering orders: {}", e.getMessage());
        }

        return dtoList;
    }

    @Override
    public List<OrderDTO> getOrdersByCustomerId(Long customerId) {
        log.info("Getting orders by customer id: {}", customerId);

        List<OrderDTO> dtoList = new ArrayList<>();

        try {
            List<Order> orders =
                    orderRepository.findByCustomer_Id(customerId);

            for (Order order : orders) {
                dtoList.add(mapToOrderDTO(order));
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return dtoList;
    }

    private OrderDTO mapToOrderDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setOrderDate(order.getOrderDate());


        Double orderTotal = 0.0;
        if (order.getCustomer() != null) {
            Customer customer = order.getCustomer();
            CustomerDTO customerDTO = new CustomerDTO();
            customerDTO.setId(customer.getId());
            customerDTO.setName(customer.getName());
            customerDTO.setAddress(customer.getAddress());
            customerDTO.setContact(customer.getContact());
            dto.setCustomer(customerDTO);
        }


        if (order.getOrderItems() != null && !order.getOrderItems().isEmpty()) {
            List<OrderItemDTO> itemDTOList = new ArrayList<>();

            for (OrderItem oi : order.getOrderItems()) {
                OrderItemDTO oiDTO = new OrderItemDTO();
                oiDTO.setQuantity(oi.getQuantity());
                oiDTO.setUnitPrice(oi.getUnitPrice());

                Double itemSubTotal = oi.getUnitPrice() * oi.getQuantity();
                orderTotal += itemSubTotal;


                if (oi.getItem() != null) {
                    Item item = oi.getItem();
                    oiDTO.setItemId(item.getItemId());

                    ItemDTO itemDTO = new ItemDTO();
                    itemDTO.setId(item.getItemId());
                    itemDTO.setItemName(item.getItemName());
                    itemDTO.setItemPrice(item.getItemPrice());
                    itemDTO.setItemQuantity(item.getItemQuantity());
                    oiDTO.setItem(itemDTO);
                }
                itemDTOList.add(oiDTO);
            }
            dto.setOrderItems(itemDTOList);
        }


        dto.setTotal(orderTotal);

        return dto;
    }
}