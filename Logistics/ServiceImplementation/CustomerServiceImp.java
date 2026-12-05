package com.Logistics.ServiceImplementation;

import java.util.List;

import org.hibernate.query.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.Logistics.DtoMapper.CustomerDtosMapping;
import com.Logistics.Dtos.CustomerRequest;
import com.Logistics.Dtos.CustomerResponse;
import com.Logistics.Entities.Customer;
import com.Logistics.Exceptions.ResourceNotFoundException;
import com.Logistics.Repositories.CustomerRepository;
import com.Logistics.Services.CustomerService;

@Service
public class CustomerServiceImp implements CustomerService {
	@Autowired
	private CustomerRepository customerrepo;
	@Autowired
	private CustomerDtosMapping customermapping;

	@Override
	public CustomerResponse createCustomer(CustomerRequest requestcustomer) {
		Customer customer=customermapping.toEntity(requestcustomer);
		Customer response=customerrepo.save(customer);
		
		return customermapping.toResponse(response);
	}

	@Override
	public CustomerResponse getCustomerById(Long id) {
		Customer response=customerrepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer not found with id : "+id) );
		return customermapping.toResponse(response);
	}

	@Override
	public List<CustomerResponse> getAllCustomers() {
		List<Customer> list=customerrepo.findAll();
		return customermapping.toResponse(list);
	}

	@Override
	public CustomerResponse updateCustomer(Long id, CustomerRequest requestcustomer) {
		
		Customer customer=customerrepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer not found with id : "+id) );
		
		 customer=customermapping.toEntity(requestcustomer);
		Customer response=customerrepo.save(customer);
		
		return customermapping.toResponse(response);
	}

	@Override
	public String deleteCustomer(Long id) {
		
		Customer customer=customerrepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer not found with id : "+id) );
		customerrepo.delete(customer);
		return "customer deleted successfully with id: "+id;
	}

}
