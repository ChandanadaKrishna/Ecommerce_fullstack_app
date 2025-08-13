package com.example.thread;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.springframework.mail.javamail.JavaMailSender;

import com.example.entity.Order;
import com.example.serviceImpl.InvoiceGenerationImpl;
import com.example.utils.SplitBatchUtil;

public class InvoiceProcessThread implements Runnable{
	
	private JavaMailSender javaMailSender;
	private List<Order> orders;
	private InvoiceGenerationImpl invoiceGeneration;
	
	public InvoiceProcessThread(JavaMailSender javaMailSender,List<Order> orders,InvoiceGenerationImpl invoiceGeneration) {
		this.javaMailSender=javaMailSender;
		this.orders=orders;
		this.invoiceGeneration=invoiceGeneration;
	}

	@Override
	public void run() {
		int size=1000;
      List<List<Order>> splitIntoBatches = SplitBatchUtil.splitIntoBatches(orders, size);
      ExecutorService executorService = Executors.newFixedThreadPool(10);
      for(List<Order> order:splitIntoBatches) {
//    	  executorService.execute(new Thread(new InvoiceBatchThread(javaMailSender, invoiceGeneration, order)));  	  
//          executorService.shutdown();
    	 Thread batchThread=new Thread (new Thread(new InvoiceBatchThread(javaMailSender, invoiceGeneration, order)));
    	     	 batchThread.start();
      }
	}

}
