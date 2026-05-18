package ProducerConsumer.withoutStandardLibrary;

public class Main {
    static void main() throws InterruptedException {
        BoundedBuffer<Integer> boundedBuffer = new BoundedBuffer<>(10);

        Thread producer = new Thread(() -> {
            int value = 1;
            try {
                while(true) {
                    boundedBuffer.put(value);
                    System.out.println("Produced value: "+value);
                    value++;
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    Integer item = boundedBuffer.take();
                    System.out.println("Consumed value: " + item);
                    Thread.sleep(1000);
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
