package com.example.service;

import com.example.dto.Login;
import com.example.dto.Register;
import com.example.dto.ResetPassword;
import com.example.entity.Customer;

public interface CustomerService {
	public Customer saveCustomer(Register register);
	  public Login login(Login login);
	  public String forgotPassword(String email) throws Exception;
	  public String resetPassword(ResetPassword password); 
}
