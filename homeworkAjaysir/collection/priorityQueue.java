package homeworkAjaysir.collection;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.PriorityQueue;

public class priorityQueue {
    public static void main(String[] args) {
        PriorityQueue<Integer> q = new PriorityQueue<>();
        q.offer(60);
        q.offer(20);        
        q.offer(30);
        System.out.println(q);
        System.out.println(q.peek());
        System.out.println(q.poll());
        System.out.println(q);
    

        Deque<Integer> q1 = new ArrayDeque<>();
        q1.offer(60);
        q1.offer(20);        
        q1.offer(30);
        System.out.println(q1);
        q1.pollFirst();
        System.out.println(q1);
        q1.pollLast();
        System.out.println(q1); 
        q1.addFirst(12);
        System.out.println(q1);
        q1.addLast(22);
        System.out.println(q1);
        q1.removeFirst();
        System.out.println(q1);
        q1.removeLast();
        System.out.println(q1);
        
       
    }
}
