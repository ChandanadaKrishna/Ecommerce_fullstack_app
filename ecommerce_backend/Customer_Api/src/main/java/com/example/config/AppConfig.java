package com.example.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.serviceImpl.CustomerServiceImpl;

@Configuration
@EnableWebSecurity
public class AppConfig {
	
	@Autowired
	private CustomerServiceImpl customerService;
    @Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
    	DaoAuthenticationProvider dao=new DaoAuthenticationProvider();
    	dao.setUserDetailsService(customerService);
		dao.setPasswordEncoder(passwordEncoder());
		return dao;
    }
    @Bean
	public AuthenticationManager authManager(AuthenticationConfiguration config) throws Exception {
	  return config.getAuthenticationManager();
	}
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
    	return httpSecurity.csrf().disable().authorizeHttpRequests(
    			auth->auth.requestMatchers("/customer/register","/customer/login","customer/forgot-password/{email}","customer/reset-password/{email}").permitAll().anyRequest().authenticated())
    			.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
    			.and().authenticationProvider(authenticationProvider()).build();
    }
}
