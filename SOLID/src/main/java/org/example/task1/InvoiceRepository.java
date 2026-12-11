package org.example.task1;

public class InvoiceRepository {
    public void save(Invoice invoice) {
        System.out.println("Saved invoice " + invoice.getInvoiceId() + " to database.");
    }
}
