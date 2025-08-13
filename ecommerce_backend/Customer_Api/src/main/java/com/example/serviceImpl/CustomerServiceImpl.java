package com.example.serviceImpl;

import java.util.Collections;
import java.util.HashSet;
import java.util.RandomAccess;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.dto.Login;
import com.example.dto.Register;
import com.example.dto.ResetPassword;
import com.example.entity.Customer;
import com.example.entity.ERole;
import com.example.entity.Role;
import com.example.exceptions.CustomerNotFoundException;
import com.example.exceptions.EmailNotFoundException;
import com.example.repository.CustomerRepository;
import com.example.repository.RolesRepository;
import com.example.service.CustomerService;
import com.netflix.discovery.converters.Auto;


@Service
public class CustomerServiceImpl implements CustomerService,UserDetailsService{
	@Autowired
	private EmailService emailService ;
	@Autowired
     private CustomerRepository customerRepository;
	@Autowired
     private RolesRepository rolesRepository;
	@Autowired
     private PasswordEncoder encoder;
          
     public Customer saveCustomer(Register register) {
    	 Customer customer = customerRepository.findByEmail(register.getEmail());
    	 if(customer == null) {
    		 customer= new Customer();
    		 customer.setName(register.getName());
    		 customer.setEmail(register.getEmail());
    		 
    		 if(customer.getPassword() != null) {
    			 customer.setPassword(encoder.encode(register.getPassword()) );
    		 }else {
    			 String password = generatePassword();
    			 customer.setPassword(encoder.encode(password));
    		 }
    		 customer.setPhone(register.getPhone());
    		 Role byRoleName = rolesRepository.findByRoleName(ERole.ROLE_USER);
    		 Set<Role> roles=new HashSet<>(); 
    		 roles.add(byRoleName);
    		 customer.setRoles(roles);
    		Customer save = customerRepository.save(customer);
    		
    		String to=register.getEmail();
    		String password = generatePassword();
    		String subject="your MyStore login credentials";
    		String link="http://localhost:3000/login";
    		emailService.sendLoginCredentials(to,password,link,subject);
    		return save;
    	 }  	 
    	 return customer;
     }
     
     private String generatePassword() {
    	 String s1="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    	 String s2="abcdefghijklmnopqrstuvwxyz";
    	 String s3="1234567890";
    	 String s=s1+s2+s3;
    	 StringBuilder sb=new StringBuilder();
    	 for(int i=0;i<5;i++) {
    		 int index=(int)Math.random() * s.length();
    		 sb.append(s.charAt(index));
    	 }
    	 return sb.toString();
     }
     
     
     public Login login(Login login) {
    	 Customer customer = customerRepository.findByEmailAndPassword(login.getEmail(), login.getPassword());
          if(customer != null) {
        	  return login;
          }	
          return null;
     }
     
     public String forgotPassword(String email) throws Exception {
    	 Customer customer = customerRepository.findByEmail(email);
    	 if(customer != null) {
    		 String subject ="reset password fuctionality";
    		 String to=customer.getEmail();
    		 String resetlink="http://localhost:3000/resetPwd/"+email;
    		 emailService.sendMime(subject, resetlink, to);
    		 return "check your registred email to reset password";
    		
    	 }
    	 throw new EmailNotFoundException("invalid email id");
     }
     
     
     public String resetPassword(ResetPassword password) {
    	 Customer customer = customerRepository.findByEmail(password.getEmail());
    	 if(password.getNewPassword().equals(password.getConfirmPassword())) {
    		  customer.setPassword(encoder.encode(password.getConfirmPassword()) );
    		  customerRepository.save(customer);
    		  return "password reset sucessfully";
    	 }
    	 return "newpassword does not match with confirm password";
     }

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Customer customer = customerRepository.findByEmail(username);
		if(customer == null) {
			throw new CustomerNotFoundException("customer not found");
		}
		return new User(customer.getEmail(), customer.getPassword(), customer.getRoles().stream().map(role->new SimpleGrantedAuthority(role.getRoleName().name())).collect(Collectors.toList()));
	}



     
}
