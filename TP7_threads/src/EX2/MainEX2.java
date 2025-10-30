package EX2;

import java.util.Random;

public class MainEX2 {

	public static void main(String[] args) {
		 Runnable task = () -> {
	            Random rand = new Random();
	            String name = Thread.currentThread().getName();
	            for (int i = 1; i <= 10; i++) {
	                try {
	                    Thread.sleep(rand.nextInt(201)); // 0..200 ms
	                } catch (InterruptedException e) {
	                    Thread.currentThread().interrupt();
	                    return;
	                }
	                System.out.println(name + " - action " + i);
	            }
	        };

	        Thread t1 = new Thread(task, "Thread-A");
	        Thread t2 = new Thread(task, "Thread-B");
	        Thread t3 = new Thread(task, "Thread-C");

	        t1.start();
	        t2.start();
	        t3.start();

	        // Le thread principal attend la fin des 3 threads
	        try {
	            t1.join();
	            t2.join();
	            t3.join();
	        } catch (InterruptedException e) {
	            Thread.currentThread().interrupt();
	        }
	        System.out.println("Main: tous les threads sont terminés.");

	}

}
