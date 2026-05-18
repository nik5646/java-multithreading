package ProducerConsumer.withReentrantLock;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

//Key Points:
//ReentrantLock with separate Conditions improves Producer-Consumer implementation
// by maintaining dedicated wait queues for producers and consumers,
// avoiding unnecessary wakeups caused by notifyAll(),
// and providing better concurrency control similar to BlockingQueue implementations.
//Condition = advanced wait queue attached to ReentrantLock
public class BoundedBuffer<T> {
    private final Queue<T> queue = new LinkedList<>();
    private final int capacity;

    //Explicit locks
    private final ReentrantLock lock = new ReentrantLock();
    //Separate Condition for producer and consumer
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public BoundedBuffer(int capacity) {
        this.capacity = capacity;
    }

    public void put(T item) throws InterruptedException {
        lock.lock();
        try {
            while (queue.size() == capacity) {
                System.out.println("Buffer full, producer waiting...");
                notFull.await();
            }
            queue.add(item);
            System.out.println("Produced: " + item);
            //Signal consumer
            notEmpty.signal();
        }
        finally {
            lock.unlock();
        }

    }

    public T take() throws InterruptedException {
       lock.lock();
       try {
           while(queue.isEmpty()) {
               System.out.println("Buffer empty, consumer waiting...");
               notEmpty.await();
           }
           T item = queue.remove();
           System.out.println("Consumed: " + item);
           notFull.signal();
           return item;
       }
       finally {
           lock.unlock();
       }
    }

    public int size() {
        lock.lock();
        try {
            return queue.size();
        } finally {
            lock.unlock();
        }
    }
}
