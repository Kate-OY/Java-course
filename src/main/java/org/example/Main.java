package org.example;

public class Main {

    public static void main(String[] args) {
        double pricePerUnit = 25.5; // цена одной единицы товара
        double weightPerUnit = 0.8;  // вес одной единицы в килограммах
        int quantity = 4;            // количество единиц
        boolean hasDiscount = true;   // есть ли льгота на пошлину

        double totalPrice = getTotalPrice(pricePerUnit, quantity);
        double totalWeight = getTotalWeight(weightPerUnit, quantity);
        int deliveryCost = getDelivery(totalWeight);
        double discountCost = getDiscount(totalPrice, hasDiscount);
        double priceWithDiscount = priceWithDiscount(totalPrice, discountCost);
        double dutyCost = getDuty(priceWithDiscount, hasDiscount);
        double orderTotalPrice = getTotalPriceWithCalculation(priceWithDiscount, deliveryCost, dutyCost);

        System.out.println("Total price: " + totalPrice);
        System.out.println("Total weight: " + totalWeight);
        System.out.println("Delivery cost: " + deliveryCost);
        System.out.println("Discount cost: " + discountCost);
        System.out.println("Duty cost: " + dutyCost);
        System.out.println("Total price with discount, delivery and duty: " + orderTotalPrice);

    }
    public static double getTotalPrice(double pricePerUnit, int quantity) {
        return pricePerUnit * quantity;
    }

    public static double getTotalWeight(double weightPerUnit, int quantity) {
        return weightPerUnit * quantity;
    }

    public static int getDelivery(double totalWeight){
        if (totalWeight <= 2) {
            return 5;
        }
        return 12;
    }

    public static double getDiscount(double totalPrice, boolean hasDiscount){
        if (hasDiscount && totalPrice > 50) {
           return totalPrice * 0.1;
        }
        return 0;
    }

    public static double priceWithDiscount(double totalPrice, double discountCost) {
        return totalPrice - discountCost;
    }

    public static double getDuty(double priceWithDiscount, boolean hasDiscount) {
        if (!hasDiscount && priceWithDiscount > 100) {
            return priceWithDiscount * 0.1;
        }
        return 0;
    }

    public static double getTotalPriceWithCalculation(double priceWithDiscount, int deliveryCost, double dutyCost){
        return priceWithDiscount + deliveryCost + dutyCost;
    }
}