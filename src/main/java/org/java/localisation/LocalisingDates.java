package org.java.localisation;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

public class LocalisingDates {

    public static void main(String[] args) {
        Locale locUS = Locale.US;
        Locale locFrench = new Locale("fr", "FR");
        Locale locGerman = Locale.GERMAN;

        LocalDateTime ldt = LocalDateTime.now();
        System.out.println(ldt);

        DateTimeFormatter dateMediumStyle = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM);
        System.out.println("DateTimeFormatter - date, medium style ===========");
        System.out.println(dateMediumStyle.withLocale(locUS).format(ldt)); // Feb 11, 2025
        System.out.println(dateMediumStyle.withLocale(locFrench).format(ldt)); // 11 févr. 2025
        System.out.println(dateMediumStyle.withLocale(locGerman).format(ldt)); // 11.02.2025

        System.out.println("DateTimeFormatter - time, short style ===========");
        DateTimeFormatter timeShortStyle = DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT);
        System.out.println(timeShortStyle.withLocale(locUS).format(ldt)); // 1:54 PM
        System.out.println(timeShortStyle.withLocale(locFrench).format(ldt)); // 13:54
        System.out.println(timeShortStyle.withLocale(locGerman).format(ldt)); // 13:54

        System.out.println("DateTimeFormatter - date-time, short style ===========");
        DateTimeFormatter dateTimeShortStyle = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT);
        System.out.println(dateTimeShortStyle.withLocale(locUS).format(ldt)); // 2/11/25, 1:59 PM
        System.out.println(dateTimeShortStyle.withLocale(locFrench).format(ldt)); // 11/02/2025 13:59
        System.out.println(dateTimeShortStyle.withLocale(locGerman).format(ldt)); // 11.02.25, 13:59

    }
}
