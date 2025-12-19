package org.java.nio;

import java.nio.file.Path;
import java.nio.file.Paths;

public class RelativizeExamples {

    public static void main(String[] args) {
        //relativePaths();
        //absolutePaths();
        mixPaths();
    }

    public static void relativePaths() {

        // two relatives paths - both are assumed to be in the same current working directory
        Path p1 = Paths.get("cattle.txt");
        Path p2 = Paths.get("farm/horses.txt");

        System.out.println("p1.relativize(p2): " + p1.relativize(p2)); // p1.relativize(p2): ..\farm\horses.txt
        System.out.println("p2.relativize(p1): " + p2.relativize(p1)); // p2.relativize(p1): ..\..\cattle.txt
    }

    public static void absolutePaths() {

        // two absolute paths
        Path p1 = Paths.get("c:\\cattle.txt");
        Path p2 = Path.of("c:/home/farm/horses.txt");

        System.out.println("p1.relativize(p2): " + p1.relativize(p2)); // p1.relativize(p2): ..\home\farm\horses.txt
        System.out.println("p2.relativize(p1): " + p2.relativize(p1)); // p2.relativize(p1): ..\..\..\cattle.txt
    }

    public static void mixPaths() {
        Path p1 = Paths.get("cattle.txt");
        Path p2 = Path.of("c:\\cattle.txt");

        System.out.println("p1.relativize(p2): " + p1.relativize(p2)); // Exception in thread "main" java.lang.IllegalArgumentException: 'other' is different type of Path
        System.out.println("p2.relativize(p1): " + p2.relativize(p1)); // Exception in thread "main" java.lang.IllegalArgumentException: 'other' is different type of Path
    }
}
