package com.eltex;


public class Main {
    static void main() {
        IO.println("Введите валюту: 1 – RUB, 2 – BYN, 3 – KZT");
        final var currencyChoice = Integer.parseInt(IO.readln());

        String currencySymbol = switch (currencyChoice) {
            case 1 -> "₽";
            case 2 -> "Br";
            case 3 -> "₸";
            default -> "";
        };

        IO.println("Введите сумму покупок за прошлый год");
        final var clientYearPurchases = Integer.parseInt(IO.readln());

        final var discount = 0.02;
        final var discountStart = 3_000;

        final double totalDiscount;
        if (clientYearPurchases >= discountStart) {
            totalDiscount = clientYearPurchases * discount;
        } else totalDiscount = 0;

        if (totalDiscount == 0) {
            System.out.print("Попробуйте нашу новую подписку и сэкономьте 2%");
        } else System.out.printf("За прошлый год вы бы сэкономили с подпиской %s %s", totalDiscount, currencySymbol);
    }
}
