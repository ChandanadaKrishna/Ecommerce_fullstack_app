package com.example.utils;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.entity.Customer;
import com.example.repository.CustomerRepository;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtService {
	  private static final String SECRET = "357638792F423F4428472B4B6250655368566D597133743677397A2443264629";
	    @Autowired
	    private CustomerRepository customerRepository;
	    
	    private Key getSigningKey() {
	        byte[] keyBytes = Decoders.BASE64.decode(SECRET);
	        return Keys.hmacShaKeyFor(keyBytes);
	    }

	    public String generateToken(String email) {
	    	Customer customer = customerRepository.findByEmail(email);
	    	Map<String,Object> claims=new HashMap<>();
	    	 claims.put("sub", email); 
	    	claims.put("roles", customer.getRoles().stream()
	    			.map(role->role.getRoleName().name())
	    			.collect(Collectors.toList()));
	    	
	        return Jwts.builder()
	                .setClaims(claims)
	                .setIssuer("krishna")
	                .setIssuedAt(new Date(System.currentTimeMillis()))
	                .setExpiration(new Date(System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(30)))
	                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
	                .compact();
	    }

	    public Claims getClaims(String token) {
	        if (token == null || token.trim().isEmpty()) {
	            throw new IllegalArgumentException("Token cannot be null or empty");
	        }
	        return Jwts.parserBuilder()
	                .setSigningKey(getSigningKey())
	                .build()
	                .parseClaimsJws(token)
	                .getBody();
	    }

	    public boolean validateToken(String token, String username) {
	        try {
	            String usernameFromToken = getUsername(token);
	            return (username.equals(usernameFromToken) && !isTokenExpired(token));
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    public String getUsername(String token) {
	        return getClaims(token).getSubject();
	    }

	    public boolean isTokenExpired(String token) {
	        return getClaims(token).getExpiration().before(new Date(System.currentTimeMillis()));
	    }
}
