package PrintFooBar.naive;

import java.util.concurrent.atomic.AtomicBoolean;
//Correct ordering	Yes	Flag ensures strict alternation (fooTurn)
//Deadlock-free	Yes	No circular dependencies
//busy waiting	yes	Spin loop wastes CPU (wastes CPU cycle)
//Simple	Yes	Easy to understand
public class FooBar {
    private final int n;
    private final AtomicBoolean fooTurn = new AtomicBoolean(true); //foo will start first

    public FooBar(int n) {
        this.n = n;
    }

    public void foo(Runnable printFoo) throws InterruptedException{
        for(int i = 0; i < n ; i++) {

            //Spin until foo turn's
            while (!fooTurn.get()) {
                 // busy waiting wastes CPU thread will not sleep continue checking
            }

            printFoo.run();
            fooTurn.set(false);
        }
    }

    public void bar(Runnable printBar) throws InterruptedException{
        for (int i = 0; i < n; i++) {

            while (fooTurn.get()) {
                //busy waiting
            }

            printBar.run();
            fooTurn.set(true);
        }
    }

}
