package com.Logistics.Dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class CustomerRequest {

	    @NotBlank
	    private String name;

	    @NotBlank
	    @Email
	    private String email;

	    @NotBlank
	    @Pattern(regexp = "^[0-9]{10}$")
	    private String phone;

	    @NotBlank
	    private String address; 
}
