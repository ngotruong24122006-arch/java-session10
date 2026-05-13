package bai3;

public class Main {
    public static void main(String[] args) {

        Computer c = new Computer();

        double p1 = c.calculatePrice(1000);
        System.out.println("Gia 1 = " + p1);

        System.out.println();

        double p2 = c.calculatePrice(1000, 0.1);
        System.out.println("Gia 2 = " + p2);

        System.out.println();

        double p3 = c.calculatePrice(1000, 0.1, 50);
        System.out.println("Gia 3 = " + p3);
    }
}
