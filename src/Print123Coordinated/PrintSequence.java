package Print123Coordinated;

import java.util.concurrent.Semaphore;
import java.util.function.IntConsumer;

public class PrintSequence {
    private final int n;

    private final Semaphore firstSequence = new Semaphore(1);
    private final Semaphore secondSequence = new Semaphore(0);
    private final Semaphore thirdSequence = new Semaphore(0);

    public PrintSequence(int n) {
        this.n = n;
    }

    public void printFirst(IntConsumer printNumber) throws InterruptedException {
        for(int i = 1; i <= n; i += 3){
            firstSequence.acquire();
            printNumber.accept(i);
            secondSequence.release();
        }
    }

    public void printSecond(IntConsumer printNumber) throws InterruptedException {
        for(int i = 2; i <= n; i += 3){
            secondSequence.acquire();
            printNumber.accept(i);
            thirdSequence.release();
        }
    }

    public void printThird(IntConsumer printNumber) throws InterruptedException {
        for(int i = 3; i <= n; i += 3){
            thirdSequence.acquire();
            printNumber.accept(i);
            firstSequence.release();
        }
    }
}
