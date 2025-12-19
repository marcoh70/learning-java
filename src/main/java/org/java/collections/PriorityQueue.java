package org.java.collections;

import org.java.streams.streams_assignments.Book;

import java.util.*;

public class PriorityQueue {

    public static void main(String[] args) {

        Queue<String> strings = new java.util.PriorityQueue<>();
        strings.add("v");
        strings.add("p");
        strings.add("a");
        strings.forEach(System.out::println);

        Queue<Integer> nums = new java.util.PriorityQueue<>();
        nums.add(11);
        nums.add(5);
        nums.add(4);
        Iterator it = nums.iterator();
        while (it.hasNext()) {
            System.out.println(nums.remove());
        }
        System.out.println(nums);
        priorityQueueDifferentOrdering();
    }

    public static void priorityQueueDifferentOrdering(){
        // Ordering specified by a comparator at construction time
        // 1. Order by the title of the book
        // Comparator.comparing(Function)
        Comparator<Book> comparator = Comparator.comparing(b -> b.getTitle());
        Queue<Book> queue = new java.util.PriorityQueue<>(comparator);
        queue.add(new Book("Java",5.02));
        queue.add(new Book("Python", 5.36));
        queue.add(new Book("C++", 2.54));
//        System.out.println("Ordering books by title ...");
//        queue.forEach(System.out::println); // note that printing the queue doesn't show the order
        Iterator bookIterator = queue.iterator();
        while (bookIterator.hasNext()) {
            System.out.println(queue.poll());
        }
    }
}
