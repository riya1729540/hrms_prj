package org.example.task1;

public class Invoice {
    private final String invoiceId;
    private final String customerName;
    private final double amount;

    public Invoice(String invoiceId, String customerName, double amount) {
        this.invoiceId = invoiceId;
        this.customerName = customerName;
        this.amount = amount;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getAmount() {
        return amount;
    }

    public double calculateTotalWithTax(double taxRate) {
        return amount + (amount * taxRate);
    }
}
