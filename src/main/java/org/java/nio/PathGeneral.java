package org.java.nio;

import java.nio.file.Path;
import java.nio.file.Paths;

public class PathGeneral {

    public static void main(String[] args) {

        System.out.println(System.getProperty("user.dir"));

        // Path.of() is new to Java 11
        Path p1 = Path.of("lgc/java_img.png");  // relative path
        Path p2 = Path.of("c:\\lgc\\java_img.png"); // absolute path (Windows)
        Path p3 = Path.of("/lgc/java_img.png");     // absolute path (linux/mac)

        // Same as above except using varargs
        p1 = Path.of("lgc","java_img.png"); // relative path
        p2 = Path.of("c:", "lgc", "java_img.png"); // absolute path (Windows)
        p3 = Path.of("/", "lgc", "java_img.png"); // absolut path (linux/mac)

        // Using Paths factory class - Paths.get()
        Path p4 = Paths.get("lgc/java_img.png");
        Path p5 = Paths.get("c:\\lgc\\java_img.png");
        Path p6 = Paths.get("/lgc/java_img.png");

        // Using var args
        p4 = Paths.get("lgc", "java_img.png");
        p5 = Paths.get("c:", "lgc", "java_img.png");
        p6 = Paths.get("/", "lgc", "java_img.png");

    }
}
