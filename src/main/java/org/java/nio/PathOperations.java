package org.java.nio;

import java.nio.file.Path;

public class PathOperations {

    public static void main(String[] args) {
        Path absolutePath = Path.of("C:\\Users\\Marko\\learning\\Java\\workspaces\\JavaDataStructures&Algorithms\\learning-java\\lgc\\java_img.png");
        //pathInfo(absolutePath);
        Path relativePath = Path.of("abc\\def\\ghi\\jkl");
        pathInfo(relativePath);

    }

    public static void pathInfo(Path path) {

        System.out.println("toSting: " + path);  // toSting: C:\Users\Marko\learning\Java\workspaces\JavaDataStructures&Algorithms\learning-java\lgc\java_img.png
        System.out.println("getNameCount: " + path.getNameCount()); // getNameCount: 9
        for (int i = 0; i < path.getNameCount(); i++) {
            System.out.println("getName(" + i + "):" + path.getName(i));
        }
        System.out.println("getFileName: " +  path.getFileName()); // getFileName: java_img.png
        System.out.println("getParent: " + path.getParent());   // getParent: C:\Users\Marko\learning\Java\workspaces\JavaDataStructures&Algorithms\learning-java\lgc
        System.out.println("getRoot: " + path.getRoot());   // getRoot: C:\

        System.out.println("subpath(0,3): " + path.subpath(0,3)); // subpath(0,3): Users\Marko\learning
        System.out.println("subpath(1,4): " + path.subpath(1,4)); // subpath(1,4): Marko\learning\Java
        System.out.println("subpath(2,3): " + path.subpath(2,3)); // subpath(2,3): learning

        System.out.println("isAbsolute: " + path.isAbsolute()); // isAbsolute: true
    }
}
