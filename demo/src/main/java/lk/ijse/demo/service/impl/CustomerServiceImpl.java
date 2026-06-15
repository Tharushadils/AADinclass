package lk.ijse.demo.service.impl;


import lk.ijse.demo.dto.CustomerDTO;
import lk.ijse.demo.entity.Customer;
import lk.ijse.demo.repository.CustomerRepository;
import lk.ijse.demo.service.CustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public void saveCustomer(CustomerDTO dto) {
        log.info("Saving customer");

        try {
            Customer customer = new Customer();
            customer.setName(dto.getName());
            customer.setAddress(dto.getAddress());
            customer.setContact(dto.getContact());

            customerRepository.save(customer);

        } catch (Exception e) {
            log.error("Error saving customer: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public List<CustomerDTO> getAllCustomers() {

        List<CustomerDTO> list = new ArrayList<>();

        try {
            List<Customer> customers = customerRepository.findAll();

            for (Customer c : customers) {
                CustomerDTO dto = new CustomerDTO();
                dto.setId(c.getId());
                dto.setName(c.getName());
                dto.setAddress(c.getAddress());
                dto.setContact(c.getContact());
                list.add(dto);
            }

        } catch (Exception e) {
            log.error("Error getting customers: {}", e.getMessage());
        }

        return list;
    }

    @Override
    public CustomerDTO getCustomerById(Long id) {

        try {
            Optional<Customer> optional = customerRepository.findById(id);

            if (optional.isEmpty()) {
                throw new RuntimeException("Customer not found");
            }

            Customer c = optional.get();

            CustomerDTO dto = new CustomerDTO();
            dto.setId(c.getId());
            dto.setName(c.getName());
            dto.setAddress(c.getAddress());
            dto.setContact(c.getContact());

            return dto;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public CustomerDTO updateCustomer(CustomerDTO dto) {

        try {
            Optional<Customer> optional = customerRepository.findById(dto.getId());

            if (optional.isEmpty()) {
                throw new RuntimeException("Customer not found");
            }

            Customer customer = optional.get();
            customer.setName(dto.getName());
            customer.setAddress(dto.getAddress());
            customer.setContact(dto.getContact());

            customerRepository.save(customer);

            return dto;

        } catch (Exception e) {
            log.error("Error updating customer: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public List<CustomerDTO> filterCustomersByName(String name) {

        List<CustomerDTO> list = new ArrayList<>();

        try {
            List<Customer> customers =
                    customerRepository.findByNameContainingIgnoreCase(name);

            for (Customer c : customers) {
                CustomerDTO dto = new CustomerDTO();
                dto.setId(c.getId());
                dto.setName(c.getName());
                dto.setAddress(c.getAddress());
                dto.setContact(c.getContact());
                list.add(dto);
            }

        } catch (Exception e) {
            log.error("Error filtering customers: {}", e.getMessage());
        }

        return list;
    }
}
