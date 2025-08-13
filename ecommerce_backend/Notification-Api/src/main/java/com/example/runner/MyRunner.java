package com.example.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.thread.InvoiceBatchScheduler;
@Component
public class MyRunner implements CommandLineRunner{
	@Autowired
	private InvoiceBatchScheduler batchScheduler;

	@Override
	public void run(String... args) throws Exception {
		batchScheduler.sendInvoices();
	}

}
