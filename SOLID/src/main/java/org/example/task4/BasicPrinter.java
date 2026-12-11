package org.example.task4;

public class BasicPrinter implements Printable {
    @Override
    public void print(String document) {
        System.out.println("[BasicPrinter] Printing: " + document);
    }
}
