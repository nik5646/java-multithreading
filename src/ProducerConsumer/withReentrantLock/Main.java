package ProducerConsumer.withReentrantLock;

public class Main {
    static void main() throws InterruptedException {
        BoundedBuffer<Integer> buffer = new BoundedBuffer<>(5);

        // Producer
        Thread producer = new Thread(() -> {
            int value = 1;
            try {
                while (true) {
                    buffer.put(value++);
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        // Consumer
        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    buffer.take();
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();
    }
}
