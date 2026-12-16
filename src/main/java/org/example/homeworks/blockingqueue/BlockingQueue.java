package org.example.homeworks.blockingqueue;

import java.util.LinkedList;
import java.util.Queue;

public class BlockingQueue<T> {

    private final Queue<T> queue = new LinkedList<>();
    private final int MAX_SIZE = 10;

    public synchronized void enqueue(T element) throws InterruptedException {
        while (queue.size() >= MAX_SIZE) {
            wait();
        }
        queue.offer(element);
        notifyAll();
    }

    public synchronized T dequeue() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }
        T value = queue.poll();
        notifyAll();
        return value;
    }

    public int size() {
        return queue.size();
    }

}
