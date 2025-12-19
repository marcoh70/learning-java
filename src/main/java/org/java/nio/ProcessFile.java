package org.java.nio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class ProcessFile {

    public static void main(String[] args) {
        System.out.println(loadCats("nio/cats"));
    }

    public static List<Cat> loadCats(String fileName) {
        List<Cat> cats = new ArrayList<>();

        try(Stream<String> stream = Files.lines(Paths.get(fileName))) {
            stream.forEach( line -> {
                String[] catArray = line.split("/");
                cats.add(new Cat(catArray[0], catArray[1]));
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return cats;
    }
}

class Cat {
    String name;
    String color;

    public Cat(String name, String color) {
        this.name = name;
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Cat{" +
                "name='" + name + '\'' +
                ", color='" + color + '\'' +
                '}';
    }
}
