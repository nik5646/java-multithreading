package ProducerConsumer.withoutStandardLibrary;

import java.util.LinkedList;
import java.util.Queue;

//Key Points:
//Line 21-23: while loop handles spurious wakeups (never use if)
//Line 26: notifyAll() wakes all waiters since both producers and consumers might be waiting
//Line 30-32: Same wait pattern for consumers
//synchronized ensures only one thread accesses the queue at a time
public class BoundedBuffer<T> {
    private final Queue<T> queue = new LinkedList<>();
    private final int capacity;

    public BoundedBuffer(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void put(T item) throws InterruptedException {
        // Wait while buffer is full
        while(queue.size() >= capacity){
            wait(); // Release lock and sleep
        }

        queue.add(item);
        notifyAll(); // Wake consumers waiting for items
    }

    public synchronized T take() throws InterruptedException {
        while(queue.isEmpty()) {
            wait();
        }

        T item = queue.remove();
        notifyAll(); // Wake producers waiting for space
        return item;
    }

    public synchronized int size() {
        return queue.size();
    }
}
