package com.example.serviceImpl;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.springframework.stereotype.Service;

import com.example.entity.Order;
import com.example.entity.OrderItem;
import com.example.service.InvoiceGenerator;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfDocument;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;



@Service
public class InvoiceGenerationImpl implements InvoiceGenerator{
	private static final String INVOICE_DIR = "D:/invoice/";
    public String  invoiceGenerate(Order order) {
    	  String invoicePath = INVOICE_DIR + "invoice-" + order.getOrderId() + ".pdf";
          try {
              // Ensure directory exists
              File dir = new File(INVOICE_DIR);
              if (!dir.exists()) {
                  dir.mkdirs();
              }

              // Create PDF document
              Document document = new Document();
              PdfWriter.getInstance(document, new FileOutputStream(invoicePath));
              document.open();

              // Font styles
              Font boldFont = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);

              // Header
              Paragraph header = new Paragraph("Your Invoice", boldFont);
              header.setAlignment(Element.ALIGN_CENTER);
              document.add(header);
              document.add(new Paragraph("\n"));

              // Order Details
              document.add(new Paragraph("Order ID: " + order.getOrderId()));
              document.add(new Paragraph("Customer: " + order.getCustomer().getName()));
              document.add(new Paragraph("\n"));

              // Order Items Table
              PdfPTable table = new PdfPTable(4);
              table.setWidthPercentage(100);
              table.setSpacingBefore(10f);
              table.setSpacingAfter(10f);

              // Table headers
              table.addCell(getCell("Item Name", true));
              table.addCell(getCell("Quantity", true));
              table.addCell(getCell("UnitPrice", true));
              table.addCell(getCell("NetPrice", true));

              // Add items to table
              for (OrderItem item : order.getOrderItem()) {
                  table.addCell(getCell(item.getProductName(), false));
                  table.addCell(getCell(String.valueOf(item.getQuantity()), false));
                  table.addCell(getCell("$" + item.getUnit_price(), false));
                  table.addCell(getCell("$" + (item.getUnit_price()* item.getQuantity()), false));
              }

              document.add(table);
              document.add(new Paragraph("\nTotal Price: $" + order.getTotalPrice(), boldFont));

              document.close();
          } catch (FileNotFoundException | DocumentException e) {
              e.printStackTrace();
          }
          return invoicePath;
      }

      // Utility method to create table cells
      private PdfPCell getCell(String text, boolean isHeader) {
          Font font = isHeader ? new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD) : new Font(Font.FontFamily.HELVETICA, 12);
          PdfPCell cell = new PdfPCell(new Phrase(text, font));
          cell.setHorizontalAlignment(Element.ALIGN_CENTER);
          return cell;
      }
}
