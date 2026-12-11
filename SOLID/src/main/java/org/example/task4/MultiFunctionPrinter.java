package org.example.task4;

public class MultiFunctionPrinter implements Printable, Scannable {
    @Override
    public void print(String document) {
        System.out.println("[MultiFunctionPrinter] Printing: " + document);
    }

    @Override
    public void scan(String document) {
        System.out.println("[MultiFunctionPrinter] Scanning: " + document);
    }
}
