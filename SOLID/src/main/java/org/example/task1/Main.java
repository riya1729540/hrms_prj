package org.example.task1;

public class Main {
    public static void main(String[] args) {
        System.out.println("Task 1: Single Responsibility Principle (SRP)");
        Invoice invoice = new Invoice("INV-101", "Riya", 500.0);

        InvoicePrinter printer = new InvoicePrinter();
        printer.print(invoice, 0.18);

        InvoiceRepository repository = new InvoiceRepository();
        repository.save(invoice);
    }
}
