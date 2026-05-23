package PrintZeroEvenOdd.LockFree;

import java.util.concurrent.atomic.AtomicInteger;

public class ZeroEvenOddLockFree {
    private final int n;
    private final AtomicInteger state = new AtomicInteger(0);  // 0=zero, 1=odd, 2=even

    public ZeroEvenOddLockFree(int n) {
        this.n = n;
    }

    public void zero(Runnable printZero) throws InterruptedException {
        for (int i = 1; i <= n; i++) {
            while (state.get() != 0) Thread.yield();
            printZero.run();
            state.set(i % 2 == 1 ? 1 : 2);  // Set to odd or even based on next number
        }
    }

    public void odd(Runnable printOdd) throws InterruptedException {
        for (int i = 1; i <= n; i += 2) {
            while (state.get() != 1) Thread.yield();
            printOdd.run();
            state.set(0);
        }
    }

    public void even(Runnable printEven) throws InterruptedException {
        for (int i = 2; i <= n; i += 2) {
            while (state.get() != 2) Thread.yield();
            printEven.run();
            state.set(0);
        }
    }
}