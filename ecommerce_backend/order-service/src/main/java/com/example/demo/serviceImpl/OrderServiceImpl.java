package com.example.demo.serviceImpl;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.json.JSONObject;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CustomerDTO;
import com.example.demo.dto.OrderResponse;
import com.example.demo.dto.PurchaseDTO;
import com.example.demo.dto.paymentPayloadDTO;
import com.example.demo.entity.Address;
import com.example.demo.entity.Customer;
import com.example.demo.entity.Order;
import com.example.demo.entity.OrderItem;
import com.example.demo.feignClient.CustomerFeignClient;
import com.example.demo.repo.AddressRepository;
import com.example.demo.repo.CustomerRepository;
import com.example.demo.repo.OrderItemRepository;
import com.example.demo.repo.OrderRepository;
import com.example.demo.service.OrderService;
import com.razorpay.RazorpayClient;

@Service
public class OrderServiceImpl implements OrderService {
	@Value("${razorpay.key.id}")
	private String razorparkey;
	@Value("${razorpay.secret.key}")
	private String razorpaysecret;
	
	@Autowired
	private OrderRepository orderRepository;
	@Autowired
	private AddressRepository addressRepository;
	@Autowired
	private CustomerRepository customerRepository;
	@Autowired
	private CustomerFeignClient customerFeignClient;
	@Autowired
	private OrderItemRepository itemRepository;
	
	private RazorpayClient razorpayClient;
	
	
    
	public OrderResponse createOrder(PurchaseDTO purchaseDTO) throws Exception {
		    
		JSONObject jsonObject=new JSONObject();
		jsonObject.put("amount", purchaseDTO.getOrder().getTotalPrice().multiply(BigDecimal.valueOf(100)));
		jsonObject.put("receipt", purchaseDTO.getOrder().getEmail());
		jsonObject.put("currency", "INR");
		this.razorpayClient= new RazorpayClient(razorparkey,razorpaysecret);
		
		com.razorpay.Order razorpayorder = razorpayClient.orders.create(jsonObject);
		
		OrderResponse response=new OrderResponse();
		response.setRazorpayid(razorpayorder.get("id"));
		response.setOrderTrakingid(generateTrakingid());
		System.out.println("======================================");
		System.out.println("razorpay id is: "+razorpayorder.get("id"));
		
		ModelMapper mapper=new ModelMapper();
		Order order = mapper.map(purchaseDTO.getOrder(), Order.class);
		order.setStatus(razorpayorder.get("status"));
		order.setRazorpayOrderId(razorpayorder.get("id"));
		order.setEmail(purchaseDTO.getOrder().getEmail());
		orderRepository.save(order);
		return response;
		
	}
	
	
	public Order updatePaymentStatus(paymentPayloadDTO payloadDTO){
		Order order=null;
		try {
			 String orderid=payloadDTO.getRazorpayorderid();
			 String paymentid=payloadDTO.getRazorpaypaymentid();
			 String paymentsignature=payloadDTO.getRazorpaysignature();
			 
			 boolean verifySignature = verifySignature(orderid, paymentid, paymentsignature);
			 if(verifySignature) {
				 order = orderRepository.findByRazorpayOrderId(orderid);
				 if(order != null) {
					 order.setStatus("CONFIRMED");
					 order.setDeliverydate(deliveryDate());
					 order.setOrdertrakingiId(generateTrakingid());
					  orderRepository.save(order);
					// return order2;
				 }
			 }
			 else {
				 System.out.println("invalid payment");
			 }
		} catch (Exception e) {
			e.printStackTrace();
		}
		return  order;
	}
	
	 private boolean verifySignature(String orderId, String paymentId, String signature) {
	        try {
	            String data = orderId + "|" + paymentId;
	            SecretKeySpec secretKeySpec = new SecretKeySpec(razorpaysecret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
	            Mac mac = Mac.getInstance("HmacSHA256");
	            mac.init(secretKeySpec);
	            byte[] hmacBytes = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
	            
	            StringBuilder sb = new StringBuilder();
	            for (byte b : hmacBytes) {
	                sb.append(String.format("%02x", b));
	            }
	            String generatedSignature = sb.toString();
	            return generatedSignature.equals(signature);
	        } catch (Exception e) {
	            e.printStackTrace(); // Handle exceptions appropriately
	            return false;
	        }
	    }
	
	
	private static String  generateTrakingid() {
		String a="QWERTYUIOPASDFGHJKLZXCVBNM";
		String b="qwertyuiopasdfghjklzxcvbnm";
		String n="1234567890";
		String s=a+b+n;
		StringBuilder sb =new StringBuilder(20);
		Random random=new Random();
		for(int i=0;i<s.length();i++) {
			int index = random.nextInt(s.length());
			sb.append(s.charAt(index));
		}
		return sb.toString();
	}
	
	public void savedata(PurchaseDTO purchaseDTO){
		//Customer byEmail = customerRepository.findByEmail(purchaseDTO.getOrder().getEmail());
//		if(byEmail == null) {
//			Customer customer = customerRepository.save(purchaseDTO.getCustomer());
//			 System.out.println("customer id is "+customer.getCid());
//		} 
		
		CustomerDTO customerDTO=new CustomerDTO();
		customerDTO.setEmail(purchaseDTO.getCustomer().getEmail());
		customerDTO.setName(purchaseDTO.getCustomer().getName());
		customerDTO.setPhone(purchaseDTO.getCustomer().getPhone());
		ResponseEntity<Customer> res = customerFeignClient.createCustomer(customerDTO);
		Customer customer=null;
		if(res.getStatusCode().is2xxSuccessful()) {
			customer = res.getBody();
		}else {
			throw new RuntimeException("Customer not found");
		}
		
		 Address address = purchaseDTO.getAddress();
		 address.setCustomer(customer);
		 addressRepository.save(address);
		 
		 Order order = purchaseDTO.getOrder();
		 order.setCustomer(customer);
		 orderRepository.save(order);
		 
		 for(OrderItem item:purchaseDTO.getOrderItem()) {
			 item.setOrder(order);
			 itemRepository.save(item);
		 }
	}
	
	public List<Order> getOrders(String email){
		List<Order> list = orderRepository.findByEmail(email);
		return list;
	}
	private  static LocalDate deliveryDate() {
		LocalDate now = LocalDate.now();
		LocalDate delivery = now.plusDays(2);
		return delivery;
	}
	
	
	
	
}
