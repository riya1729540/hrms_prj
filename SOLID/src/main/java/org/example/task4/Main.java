package org.example.task4;

public class Main {
    public static void main(String[] args) {
        System.out.println("Task 4: Interface Segregation (ISP) & Dependency Inversion (DIP)");

        Printable basicPrinter = new BasicPrinter();
        MultiFunctionPrinter mfp = new MultiFunctionPrinter();
        mfp.scan("Signed Contract");

        OrderService emailOrderService = new OrderService(new EmailSender(), basicPrinter);
        emailOrderService.placeOrder("ORD-201");

        OrderService smsOrderService = new OrderService(new SmsSender(), mfp);
        smsOrderService.placeOrder("ORD-202");
    }
}
