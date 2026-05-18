package ProducerConsumer.withStandardLibrary;

import java.util.concurrent.ArrayBlockingQueue;

public class ProducerConsumerDemo {

    static void main() throws InterruptedException {
        //use standard blocking queue
        ArrayBlockingQueue<String> queue = new ArrayBlockingQueue<>(10);

        Thread consumer = new Thread(() -> {
            try {
                while(true) {
                    String item = queue.take(); //Blocks if empty
                    if(item.equals("POISON")) {
                        break;
                    }
                    System.out.println("Consumed: "+item);
                    Thread.sleep(100); //simulate slow processing
                }
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        });

        consumer.start();

        //Produce Item
        for(int i = 1; i <= 20; i++){
            queue.put("Item-"+i);  // Blocks if full
            System.out.println("Produced: Item-" + i);
        }

        queue.put("POISON");
        consumer.join();
    }
}
