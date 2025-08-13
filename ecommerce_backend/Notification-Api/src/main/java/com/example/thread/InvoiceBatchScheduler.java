package com.example.thread;

import java.util.List;
import java.util.Objects;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.entity.Order;
import com.example.serviceImpl.InvoiceGenerationImpl;
import com.example.serviceImpl.OrderServiceImpl;

@Component
public class InvoiceBatchScheduler {
	private JavaMailSender javaMailSender;
    private InvoiceGenerationImpl invoiceGeneration;
    private OrderServiceImpl orderService;
    
    @Autowired
    public InvoiceBatchScheduler(JavaMailSender javaMailSender ,InvoiceGenerationImpl invoiceGeneration,OrderServiceImpl orderService) {
    	this.invoiceGeneration=invoiceGeneration;
    	this.javaMailSender=javaMailSender;
    	this.orderService=orderService;
    }
    
   
    
    @Scheduled(cron = "0 0 7 * * *")
    public void sendInvoices() {
    	
       List<Order> deliveryOrders = orderService.getDeliveryOrders();
       if(Objects.nonNull(deliveryOrders) && !deliveryOrders.isEmpty()) {
    	   Thread processThread=new Thread(new InvoiceProcessThread(javaMailSender, deliveryOrders, invoiceGeneration));
    	   processThread.start();
    	   System.out.println("batch sheduler starts");
       }
    }
}
