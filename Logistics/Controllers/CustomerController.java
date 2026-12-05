package com.Logistics.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Logistics.Dtos.CustomerRequest;
import com.Logistics.Dtos.CustomerResponse;
import com.Logistics.Services.CustomerService;

@RestController
@RequestMapping("/customerlogistic")
public class CustomerController {
	 @Autowired
	private CustomerService service;
	 
	     @PostMapping("/create")
		public CustomerResponse createCustomer(@RequestBody CustomerRequest requestcustomer) {
			
			return service.createCustomer(requestcustomer);
		}

		@GetMapping("/getbyid/{id}")
		public CustomerResponse getCustomerById(@PathVariable Long id) {
			return service.getCustomerById(id);
		}

		@GetMapping("getall")
		public List<CustomerResponse> getAllCustomers() {
			return service.getAllCustomers();
		}

}
