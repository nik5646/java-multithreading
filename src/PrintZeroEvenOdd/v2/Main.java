package PrintZeroEvenOdd.v2;

public class Main {
    static void main() throws InterruptedException {
        ZeroEvenOdd zeroEvenOdd = new ZeroEvenOdd(9);

        Thread zeroThread = new Thread(() -> {
            try {
                zeroEvenOdd.zero(
                        x -> System.out.print(x)
                );
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread oddThread = new Thread(() -> {
            try {
                zeroEvenOdd.odd(
                        x -> System.out.print(x)
                );
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread evenThread = new Thread(() -> {
            try {
                zeroEvenOdd.even(
                        x -> System.out.print(x)
                );
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        zeroThread.start();
        oddThread.start();
        evenThread.start();

        zeroThread.join();
        oddThread.join();
        evenThread.join();
    }
}
