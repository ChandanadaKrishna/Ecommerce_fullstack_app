package com.example.demo.filter;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import com.example.demo.service.jwtUtil;

@Component
public class AppFilter extends AbstractGatewayFilterFactory<AppFilter.Config>{
	@Autowired
	private jwtUtil jwtUtil;
	
	public static class Config{	
	}
	
	public AppFilter() {
		super(Config.class);
	}

	@Override
	public GatewayFilter apply(Config config) {
		
		return (exchange,chain)->{
			 String path = exchange.getRequest().getURI().getPath();
			if(path.contains("/create-order") || path.contains("/payment-verify")) {
				return chain.filter(exchange);
			}
			
			String token = exchange.getRequest().getHeaders().getFirst("authorization");
			System.out.println("my token is "+token);
			if(token != null && !token.trim().isEmpty()) {
				try {
					boolean validateToken = jwtUtil.validateToken(token);
					System.out.println("validation is "+validateToken);
					if(!validateToken) {
						exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
						return exchange.getResponse().setComplete();
					}
				}catch (Exception e) {
					e.printStackTrace();
					exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
					return exchange.getResponse().setComplete();
				}
			}else {
				exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
				return exchange.getResponse().setComplete();
			}
			return chain.filter(exchange);
		};
	}
	
}


	

