package org.java.nio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class FileAttributes {

    public static void main(String[] args) {
        checkAttributes(Path.of("lgc/java_img.jpg"));
        checkAttributes(Path.of("lgc"));
    }

    public static void checkAttributes(Path path) {
        System.out.println(path);
        System.out.println("Files.isDirecotory: " + Files.isDirectory(path));
        System.out.println("Files.isRegularFile: " + Files.isRegularFile(path));
        System.out.println("Files.isSymbolicLink: " + Files.isSymbolicLink(path));
        System.out.println("Files.isReadable: " + Files.isReadable(path));
        System.out.println("Files.isWritable: " + Files.isWritable(path));
        System.out.println("Files.isExecutable: " + Files.isExecutable(path));

        try {
            System.out.println("Is hidden: " + Files.isHidden(path));
            System.out.println("Size: " + Files.size(path));
            System.out.println("getLastModifiedTime: " + Files.getLastModifiedTime(path));
            long millisFromEpoch = Files.getLastModifiedTime(path).toMillis();
            ZonedDateTime zdt = FileTime.fromMillis(millisFromEpoch).toInstant().atZone(ZoneId.of("Europe/Dublin"));
            System.out.println(zdt);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
