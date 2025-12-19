package org.java.localisation;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

public class LocalisingNumbersAndCurrency {

    public static void numbers() {

        double n = 77_000.11;
        System.out.println(NumberFormat.getInstance().format(n)); // 77,000.11
        System.out.println(NumberFormat.getNumberInstance(Locale.US).format(n)); // 77,000.11
        System.out.println(NumberFormat.getNumberInstance(Locale.ITALY).format(n)); // 77.000,11
        System.out.println(NumberFormat.getNumberInstance(Locale.FRANCE).format(n)); // 77 000,11
    }

    public static void currency() {

        double n = 23.50;
        System.out.println(NumberFormat.getInstance().format(n)); // 23.5
        System.out.println(NumberFormat.getCurrencyInstance(Locale.US).format(n)); // $23.50
        System.out.println(NumberFormat.getCurrencyInstance(Locale.ITALY).format(n)); // 23,50 €
        System.out.println(NumberFormat.getCurrencyInstance(Locale.FRANCE).format(n)); // 23,50 €
    }

    public static void parseNumbers() {
        System.out.println("Parsing numbers =================");
        String us = "77,000.11", italian = "77.000,11", frech = "77000,11";
        try {
            System.out.println(NumberFormat.getNumberInstance(Locale.US).parse(us)); // 77000.11
            System.out.println(NumberFormat.getNumberInstance(Locale.ITALY).parse(italian)); // 77000.11
            System.out.println(NumberFormat.getNumberInstance(Locale.FRANCE).parse(frech)); // 77000.11
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public static void parseCurrencies() {
        System.out.println("Parsing currencies =================");
        String us = "$23.50", irishCurrency = "€ 23.22", italianCurrency = "23,22 €";
        try {
            System.out.println(NumberFormat.getCurrencyInstance(Locale.US).parse(us)); // 23.5
            //System.out.println(NumberFormat.getCurrencyInstance(Locale.ITALY).parse(italianCurrency)); // 23.5
            //System.out.println(NumberFormat.getCurrencyInstance().parse(irishCurrency)); // 23.5
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public static void customFormats() {
        // Decimal format specifies the custom format
        // # means leave it out if we don't have a digit in this position
        // 0 means insert 0 if we don't have a digit in this position
        System.out.println("Custom formats ==============");
        double n = 77_000.11;
        System.out.println(new DecimalFormat("€#,###,###.#").format(n)); // €77,000.1
        System.out.println(new DecimalFormat("€0,000,000.0").format(n)); // €0,077,000.1
    }

    public static void main(String[] args) {
        numbers();
        currency();
        parseNumbers();
        parseCurrencies();
        parseCurrencies();
        customFormats();
    }
}
