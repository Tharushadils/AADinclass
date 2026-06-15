package lk.ijse.demo.service;

import lk.ijse.demo.dto.CustomerDTO;

import java.util.List;

public interface CustomerService {
    void saveCustomer(CustomerDTO customerDTO);
    List<CustomerDTO> getAllCustomers();
    CustomerDTO getCustomerById(Long id);
    CustomerDTO updateCustomer(CustomerDTO customerDTO);
    List<CustomerDTO> filterCustomersByName(String name);
}
