package org.example.task4;

public class OrderService {
    private final NotificationSender notificationSender;
    private final Printable receiptPrinter;

    public OrderService(NotificationSender notificationSender, Printable receiptPrinter) {
        this.notificationSender = notificationSender;
        this.receiptPrinter = receiptPrinter;
    }

    public void placeOrder(String orderId) {
        receiptPrinter.print("Receipt for order " + orderId);
        notificationSender.send("Order " + orderId + " confirmed!");
    }
}
