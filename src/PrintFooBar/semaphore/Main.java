package PrintFooBar.semaphore;

public class Main {
    static void main() throws InterruptedException {
        FooBar fooBar = new FooBar(5);

        Thread fooThread = new Thread(() -> {
            try {
                fooBar.foo(() -> System.out.println("Foo"));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread barThread = new Thread(() -> {
            try {
                fooBar.bar(() -> System.out.println("Bar"));
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        });

        fooThread.start();
        barThread.start();
        fooThread.join();
        barThread.join();

    }
}
