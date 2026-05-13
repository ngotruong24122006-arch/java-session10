package bai3;

public class Computer {

    double calculatePrice(double basePrice) {
        System.out.println("Cong thuc: Gia goc");
        return basePrice;
    }

    double calculatePrice(double basePrice, double tax) {
        System.out.println("Cong thuc: Gia goc + VAT");
        return basePrice + (basePrice * tax);
    }

    double calculatePrice(double basePrice, double tax, double discount) {
        System.out.println("Cong thuc: Gia goc + VAT - Discount");
        return basePrice + (basePrice * tax) - discount;
    }
}
