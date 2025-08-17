public class CounterDemo {
    private static int counter = 0; //shared counter variable 

    // Thread extending Thread class to increment the counter
    static class CounterIncrementer extends Thread {
        public void run() {
            System.out.println("CounterIncrementer started");
            counter += 5000;
            System.out.println("CounterIncrementer finished, counter = " + counter);
        }
    }

    // Thread implementing Runnable interface to decrement the counter
    static class CounterDecrementer implements Runnable {
        public void run() {
            System.out.println("CounterDecrementer started");
            counter -= 3000;
            System.out.println("CounterDecrementer finished, counter = " + counter);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // Part 1: Without join()
        System.out.println("Part 1: Without join():");
        
        CounterIncrementer incrementer1 = new CounterIncrementer();
        CounterDecrementer decrementerRunnable1 = new CounterDecrementer();
        Thread decrementer1 = new Thread(decrementerRunnable1);

        incrementer1.start();
        decrementer1.start();

        System.out.println("Main thread (without join): counter = " + counter);

        // Adding a small delay to allow threads to execute
        Thread.sleep(100);

        System.out.println("\n Part 2: With join():");
      
        counter = 0;

        CounterIncrementer incrementer2 = new CounterIncrementer();
        CounterDecrementer decrementerRunnable2 = new CounterDecrementer();
        Thread decrementer2 = new Thread(decrementerRunnable2);

        incrementer2.start();
        decrementer2.start();

        incrementer2.join();
        decrementer2.join();

        System.out.println("Main thread (with join): Final counter = " + counter);
    }
}
