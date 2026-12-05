package com.Logistics.DtoMapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.Logistics.Dtos.CustomerRequest;
import com.Logistics.Dtos.CustomerResponse;
import com.Logistics.Entities.Customer;

@Mapper(componentModel = "spring")
public interface CustomerDtosMapping {
  
	Customer toEntity(CustomerRequest request);
	CustomerResponse toResponse(Customer response);
	List<CustomerResponse> toResponse(List<Customer> response);
}
