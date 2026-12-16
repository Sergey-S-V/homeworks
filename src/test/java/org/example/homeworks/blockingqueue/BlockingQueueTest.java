package org.example.homeworks.blockingqueue;

import org.junit.jupiter.api.Test;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class BlockingQueueTest {

    @Test
    void shouldAddElementToQueue() throws InterruptedException {
        BlockingQueue<Integer> queue = new BlockingQueue<>();
        queue.enqueue(10);

        assertEquals(1, queue.size());
    }

    @Test
    void shouldRemoveElementFromQueue() throws InterruptedException {
        BlockingQueue<Integer> queue = new BlockingQueue<>();
        queue.enqueue(10);

        assertEquals(1, queue.size());
        assertEquals(10, queue.dequeue());
        assertEquals(0, queue.size());
    }

    @Test
    void shouldFollowFifoOrder() throws InterruptedException {
        BlockingQueue<Integer> queue = new BlockingQueue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);

        assertEquals(1, queue.dequeue());
        assertEquals(2, queue.dequeue());
        assertEquals(3, queue.dequeue());
    }


    @Test
    void dequeueShouldBlockWhenQueueIsEmpty() throws Exception {
        BlockingQueue<Integer> queue = new BlockingQueue<>();
        ExecutorService executor = Executors.newSingleThreadExecutor();

        try {
            Future<Integer> future = executor.submit(queue::dequeue);

            Thread.sleep(200);

            assertFalse(future.isDone());

            queue.enqueue(42);

            assertEquals(42, future.get(2, TimeUnit.SECONDS));
        } finally {
            executor.shutdownNow();
        }
    }

    @Test
    void consumerShouldWakeUpAfterEnqueue() throws Exception {
        BlockingQueue<Integer> queue = new BlockingQueue<>();
        ExecutorService executor = Executors.newSingleThreadExecutor();

        try {
            Future<Integer> future = executor.submit(() -> queue.dequeue());

            queue.enqueue(100);

            assertEquals(100, future.get(2, TimeUnit.SECONDS));
        } finally {
            executor.shutdownNow();
        }
    }

}
