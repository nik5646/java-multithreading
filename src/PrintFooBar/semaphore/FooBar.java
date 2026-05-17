package PrintFooBar.semaphore;

import java.util.concurrent.Semaphore;

//Correct ordering	Yes	  Semaphore handoff ensures alternation
//Deadlock-free	    Yes	  Linear dependency, no cycle
//No busy waiting	Yes	  Semaphores block efficiently
//Simple	        Yes	  Elegant ping-pong pattern
public class FooBar {
    private final int n;
    private final Semaphore fooSemaPhore = new Semaphore(1); // Foo goes first or gets permit
    private final Semaphore barSemaphore = new Semaphore(0); // Bar waits as first

    public FooBar(int n) {
        this.n = n;
    }

    public void foo(Runnable printFoo) throws InterruptedException {
        for(int i = 0; i < n; i++) {
            fooSemaPhore.acquire();
            printFoo.run();
            barSemaphore.release(); // Signal bar's turn
        }
    }

    public void bar(Runnable printBar) throws InterruptedException {
        for(int i = 0; i < n; i++){
            barSemaphore.acquire();
            printBar.run();
            fooSemaPhore.release(); // Signal foo's turn
        }
    }


}
