package PrintZeroEvenOdd;

import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    static void main() throws InterruptedException {
        ZeroEvenOdd zeroEvenOdd = new ZeroEvenOdd(9);

        AtomicInteger oddCount = new AtomicInteger(1);
        AtomicInteger evenCount = new AtomicInteger(2);

        Thread zeroThread = new Thread(() -> {
            try {
                zeroEvenOdd.zero(() -> System.out.print(0));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread oddThread = new Thread(() -> {
            try {
                zeroEvenOdd.odd(() -> System.out.print(oddCount.getAndAdd(2)));
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        });

        Thread evenThread = new Thread(() -> {
            try {
                zeroEvenOdd.even(() -> System.out.print(evenCount.getAndAdd(2)));
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        });

        zeroThread.start();
        oddThread.start();
        evenThread.start();

        zeroThread.join();
        evenThread.join();
        oddThread.join();
    }
}
