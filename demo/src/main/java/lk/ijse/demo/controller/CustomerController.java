package lk.ijse.demo.controller;

import lk.ijse.demo.constant.CommonResponse;
import lk.ijse.demo.dto.CustomerDTO;
import lk.ijse.demo.service.CustomerService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static lk.ijse.demo.constant.ResponseMessage.SUCCESS;
import static lk.ijse.demo.constant.ResponseStatusCode.OPERATION_SUCCESS;

@RestController
@RequestMapping(value = "v1/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse saveCustomer(@RequestBody CustomerDTO customerDTO) {
        customerService.saveCustomer(customerDTO);
        return new CommonResponse(
                OPERATION_SUCCESS,
                "Customer saved successfully"
        );
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse searchCustomer(@PathVariable Long id) {
        CustomerDTO customer = customerService.getCustomerById(id);
        return new CommonResponse(
                OPERATION_SUCCESS,
                customer,
                SUCCESS
        );
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateCustomer(@RequestBody CustomerDTO customerDTO) {
        CustomerDTO updatedCustomer = customerService.updateCustomer(customerDTO);
        return new CommonResponse(
                OPERATION_SUCCESS,
                updatedCustomer,
                SUCCESS
        );
    }

    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getAllCustomers() {
        List<CustomerDTO> customers = customerService.getAllCustomers();
        return new CommonResponse(
                OPERATION_SUCCESS,
                customers,
                SUCCESS
        );
    }

    @GetMapping(value = "/filter", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse filterCustomers(@RequestParam(value = "name") String name) {
        List<CustomerDTO> customers = customerService.filterCustomersByName(name);
        return new CommonResponse(
                OPERATION_SUCCESS,
                customers,
                SUCCESS
        );
    }
}