package org.java.nio;

import java.nio.file.Path;
import java.nio.file.Paths;

public class NormalizeExamples {

    public static void main(String[] args) {

        Path p1 = Path.of("./x/y/.../sean.txt");
        System.out.println(p1.normalize());

        Path p2 = Path.of("/x/y/../z");
        System.out.println(p2.normalize());

        Path p3 = Paths.get(".\\a");
        System.out.println(p3.normalize());

        Path p4 = Paths.get("../x/y");
        System.out.println(p4.normalize());

        // Using normalize() to better compare different paths
        Path p5 = Paths.get("a/b/../../x.y");
        Path p6 = Paths.get("x.y");
        System.out.println(p5.normalize()); // x.y
        System.out.println(p6.normalize()); // x.y
        System.out.println(p5.equals(p6));  // false
        System.out.println(p5.normalize().equals(p6)); // true
    }
}
