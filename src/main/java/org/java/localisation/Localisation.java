package org.java.localisation;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

public class Localisation {

    public static void main(String[] args) {
        Locale locale = Locale.getDefault();
        System.out.println(locale);

        creatingLocales();
    }

    public static void creatingLocales() {

        Locale locale = new Locale("en", "US");
        System.out.println(locale);

        Locale locale1 = Locale.CHINA;
        System.out.println(locale1.getDisplayCountry());
        System.out.println(locale1.getCountry());
        System.out.println(locale1);

        Locale locale2 = new Locale.Builder().setRegion("KW").setLanguage("ar").build();
        System.out.println(locale2);

    }
}
