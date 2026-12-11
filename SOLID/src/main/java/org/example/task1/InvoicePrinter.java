package org.example.task1;

public class InvoicePrinter {
    public void print(Invoice invoice, double taxRate) {
        System.out.println("=== Invoice ===");
        System.out.println("ID       : " + invoice.getInvoiceId());
        System.out.println("Customer : " + invoice.getCustomerName());
        System.out.printf("Subtotal : $%.2f%n", invoice.getAmount());
        System.out.printf("Total    : $%.2f%n", invoice.calculateTotalWithTax(taxRate));
    }
}
