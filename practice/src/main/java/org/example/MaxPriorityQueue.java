package org.example;

import java.util.Collections;
import java.util.PriorityQueue;

public class MaxPriorityQueue
{
    public static void main(String[] args)
    {
        PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Collections.reverseOrder());

        maxPQ.add(10);
        maxPQ.add(20);
        maxPQ.add(30);

        System.out.println(maxPQ.poll());
        System.out.println(maxPQ.peek());
        System.out.println(maxPQ.poll());
    }
}
