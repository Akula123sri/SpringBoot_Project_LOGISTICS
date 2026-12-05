package com.Logistics.Services;

import java.util.List;

import com.Logistics.Dtos.CustomerRequest;
import com.Logistics.Dtos.CustomerResponse;


public interface CustomerService {

	 CustomerResponse createCustomer(CustomerRequest requestcustomer);

	    CustomerResponse getCustomerById(Long id);

	    List<CustomerResponse> getAllCustomers();

	    CustomerResponse updateCustomer(Long id, CustomerRequest requestcustomer);

	    String deleteCustomer(Long id);
}
