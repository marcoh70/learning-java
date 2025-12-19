package org.java.nio;

import java.nio.file.Path;
import java.nio.file.Paths;

public class ResolveExamples {

    public static void main(String[] args) {
        String absolutePath = System.getProperty("user.dir");
        Path absolute = Path.of(absolutePath);
        Path relativePath = Path.of("nio");
        Path file = Path.of("name.txt");

        System.out.println("absolute.resolve(relative): " +  absolute.resolve(relativePath)); // absolute.resolve(relative): C:\Users\Marko\learning\Java\workspaces\JavaDataStructures&Algorithms\learning-java\nio
        System.out.println("absolute.resolve(file): " + absolute.resolve(file)); // absolute.resolve(file): C:\Users\Marko\learning\Java\workspaces\JavaDataStructures&Algorithms\learning-java\name.txt
        System.out.println("relative.resolve(file): " + relativePath.resolve(file)); // relative.resolve(file): nio\name.txt

        // trying to resolve an absolute path within anything just returns absolute path
        System.out.println("relative.resolve(absolute): " +  relativePath.resolve(absolute)); // relative.resolve(absolute): C:\Users\Marko\learning\Java\workspaces\JavaDataStructures&Algorithms\learning-java
        System.out.println("file.resolve(absolute): " +  file.resolve(absolute)); // file.resolve(absolute): C:\Users\Marko\learning\Java\workspaces\JavaDataStructures&Algorithms\learning-java
        System.out.println("absolute.resolve(absolute): " + absolute.resolve(absolute)); // absolute.resolve(absolute): C:\Users\Marko\learning\Java\workspaces\JavaDataStructures&Algorithms\learning-java

        // Be careful with this case
        Path p1 = Path.of("dir");
        Path p2 = Paths.get("sk.txt");

        System.out.println("p1.resolve(p2): " + p1.resolve(p2)); // p1.resolve(p2): dir\sk.txt
        System.out.println("p2.resolve(p1): " +  p2.resolve(p1)); // p2.resolve(p1): sk.txt\dir -> this path is not what we expect

    }
}
