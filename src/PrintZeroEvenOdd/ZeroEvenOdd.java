package PrintZeroEvenOdd;

import java.util.concurrent.Semaphore;

//Print 010203040506.....
public class ZeroEvenOdd {
    private final int n;
    private final Semaphore zeroSemaphore = new Semaphore(1); //Zero goes first
    private final Semaphore evenSemaphore = new Semaphore(0);
    private final Semaphore oddSemaphore = new Semaphore(0);

    public ZeroEvenOdd(int n) {
        this.n = n;
    }

    public void zero(Runnable printZero) throws InterruptedException {
        for(int i = 1; i <= n; i++) {
            zeroSemaphore.acquire();
            printZero.run();

            if(i % 2 == 1) {
                oddSemaphore.release();
            } else {
                evenSemaphore.release();
            }
        }
    }

    public void odd(Runnable printOdd) throws InterruptedException {
        for (int i = 1; i <= n; i += 2) { // i= i+2 because zero and even or  n=5 odd will be ceil(n/2)
            oddSemaphore.acquire();   // Wait for our turn
            printOdd.run();            // Print odd number
            zeroSemaphore.release();  // Signal zero's turn
        }
    }

    public void even(Runnable printEven) throws InterruptedException {
        for (int i = 2; i <= n; i += 2) { // floor(n/2)
            evenSemaphore.acquire();  // Wait for our turn
            printEven.run();           // Print even number
            zeroSemaphore.release();  // Signal zero's turn
        }
    }
}
