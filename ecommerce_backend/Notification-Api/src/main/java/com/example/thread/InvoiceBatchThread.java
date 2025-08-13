package com.example.thread;

import java.io.File;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;

import com.example.entity.Order;
import com.example.serviceImpl.InvoiceGenerationImpl;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

public class InvoiceBatchThread implements Runnable{
	
	private JavaMailSender javaMailSender;
	private InvoiceGenerationImpl invoiceGeneration;
	private List<Order> batch;

	  public InvoiceBatchThread(JavaMailSender javaMailSender,InvoiceGenerationImpl invoiceGeneration,List<Order> batch) {
		  this.batch=batch;
		  this.invoiceGeneration=invoiceGeneration;
	      this.javaMailSender=javaMailSender;
	  }
	  
	@Override
	public void run() {
		long start = System.currentTimeMillis();
        for(Order order:batch) {
        	
        	try {
        		String invoiceGenerate = invoiceGeneration.invoiceGenerate(order);
				sendEmailWithAttachment(order.getEmail(), invoiceGenerate, order.getOrdertrakingiId());
			} catch (MessagingException e) {
				e.printStackTrace();
			}
        }

        long end = System.currentTimeMillis();
        System.out.println("batch of "+batch.size()+" an d total time is :"+(end - start));
	}
	
	private void sendEmailWithAttachment(String to,String invoicePath,String subject) throws MessagingException {
		MimeMessage mimeMessage = javaMailSender.createMimeMessage();
		MimeMessageHelper messageHelper=new MimeMessageHelper(mimeMessage,true);
		messageHelper.setTo(to);
		messageHelper.setSubject("invoice with orderID #"+subject);
		messageHelper.setText("please find your invoice attached below.");
		messageHelper.addAttachment("invoice.pdf", new File(invoicePath));
		javaMailSender.send(mimeMessage);
		System.out.println("mail seded successfully");
	}
	

}
