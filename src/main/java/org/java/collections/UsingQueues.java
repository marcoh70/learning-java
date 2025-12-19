package org.java.collections;

import java.util.LinkedList;
import java.util.Queue;

public class UsingQueues {

    public static void main(String[] args) {

        // A fifo queue
        Queue<Integer> queue = new LinkedList<>();
        // add() - inserts into queue (throws exception if no space exists - if capacity is restricted)
        // offer() - inserts into queue (returns false if no space exists - capacity restricted)
        queue.add(1);       // Head -> [1]
        queue.offer(2);  // Head -> [1,2]
        queue.add(3);       // Head -> [1,2,3]
        queue.offer(4);  // Head -> [1,2,3,4]
        // element() - retrieves but does not remove the head of the queue (throws exception if queue empty)
        // peek()    - retrieves but does not remove the head of the queue (Returns null if queue empty)
        System.out.println(queue.element()); // 1
        System.out.println(queue.peek());    // 1
        System.out.println(queue); // [1,2,3,4]
        // remove() - retrieves and removes the head of this queue (throws exception if queue empty)
        // poll()   - retrieves and removes the head ot this queue (returns null if this queue is empty)
        System.out.println(queue.remove()); // 1    Head -> [2,3,4]
        System.out.println(queue.poll());   // 2    Head -> [3,4]
        System.out.println(queue);          // [3,4]

        // offer()/poll()/peek() are the preferred methods as they do not throw exceptions

     }
}
