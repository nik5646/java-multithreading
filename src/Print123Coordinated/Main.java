package Print123Coordinated;

public class Main {
    static void main() throws InterruptedException {
        PrintSequence printSequence = new PrintSequence(10);

        Thread first = new Thread(() -> {
            try {
                printSequence.printFirst(x -> System.out.println("FirstThread ->" + x));
            } catch (InterruptedException e) {
               Thread.currentThread().interrupt();
            }
        });

        Thread second = new Thread(() -> {
            try {
                printSequence.printSecond(x -> System.out.println("SecondThread ->"+ x));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread third = new Thread(() -> {
            try {
                printSequence.printThird(x -> System.out.println("ThirdThread ->"+ x));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        first.start();
        second.start();
        third.start();

        first.join();
        second.join();
        third.join();
    }
}
