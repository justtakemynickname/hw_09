package hw_09;

import hw_09.facade.FacadeDemo;
import hw_09.composite.CompositeDemo;

public class Main {
    public static void main(String[] args) {
        FacadeDemo.run();
        System.out.println("=".repeat(60) + "\n");
        CompositeDemo.run();
    }
}