package lk.ijse.demo.repository;

import lk.ijse.demo.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomer_NameContainingIgnoreCase(String customerName);
    List<Order> findByCustomer_Id(Long customerId);
}
