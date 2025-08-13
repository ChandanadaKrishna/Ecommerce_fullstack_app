package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.Login;
import com.example.dto.Register;
import com.example.dto.ResetPassword;
import com.example.entity.Customer;
import com.example.serviceImpl.CustomerServiceImpl;
import com.example.utils.JwtService;

@CrossOrigin("http://localhost:3000")
@RequestMapping("/customer")
@RestController
public class CustomerController {
	@Autowired
	private CustomerServiceImpl customerService;
	 @Autowired
	private AuthenticationManager authenticationManager;
	 @Autowired
	 private JwtService jwtService;
   
	@PostMapping("/register")
	public ResponseEntity<Customer> customerRegistration(@RequestBody Register register){
		 Customer customer = customerService.saveCustomer(register);
		return new ResponseEntity<>(customer,HttpStatus.CREATED);
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> customerLogin(@RequestBody Login login){
		   //Login login2 = customerService.login(login);
		UsernamePasswordAuthenticationToken
		authenticationToken=
				new UsernamePasswordAuthenticationToken(login.getEmail(), login.getPassword());
		  
		Authentication authenticate = authenticationManager.authenticate(authenticationToken);
		boolean authenticated = authenticate.isAuthenticated();
		if(authenticated) {
			String token = jwtService.generateToken(login.getEmail());
			return new ResponseEntity<>(token,HttpStatus.OK);
		}
		return new ResponseEntity<String>("login failure.....",HttpStatus.INTERNAL_SERVER_ERROR);
		
	}
	
	@PostMapping("/forgot-password/{email}")
	public ResponseEntity<String> forgotPassword(@PathVariable String email) throws Exception{
		String forgotPassword = customerService.forgotPassword(email);
	   return new ResponseEntity<String>(forgotPassword,HttpStatus.OK);	
	}
	
	@PostMapping("/reset-password/{email}")
	public ResponseEntity<String> passwordReset(@PathVariable String email,@RequestBody ResetPassword resetPassword){
		String string = customerService.resetPassword(resetPassword);
		return new ResponseEntity<String>(string,HttpStatus.OK);
	}
}
