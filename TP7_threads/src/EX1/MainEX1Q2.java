package EX1;

import java.util.Iterator;

@SuppressWarnings("unused")
public class MainEX1Q2 {
	
	private static final Object lock = new Object();
    private static int current = 0;   
    private static final int MAX = 20;
    
	public static void main(String[] args) {
		
		 Thread threadPr = new Thread(() -> {
	            while (true) {
	                synchronized (lock) {
	                   
	                    while (current <= MAX && current % 2 != 0) {
	                        try {
	                            lock.wait();
	                        } catch (InterruptedException e) {
	                            return;
	                        }
	                    }

	                    if (current > MAX) {
	                        lock.notifyAll(); 
	                        return;
	                    }

	                    System.out.println("Pair : " + current);
	                    current++;
	                    lock.notifyAll();
	                }
	            }
	        });

	        Thread threadIm = new Thread(() -> {
	            while (true) {
	                synchronized (lock) {
	                    
	                    while (current <= MAX && current % 2 == 0) {
	                        try {
	                            lock.wait();
	                        } catch (InterruptedException e) {
	                            return;
	                        }
	                    }

	                    if (current > MAX) {
	                        lock.notifyAll();
	                        return;
	                    }

	                    System.out.println("Impair : " + current);
	                    current++;
	                    lock.notifyAll(); 
	                }
	            }
	        });

	        threadPr.start();
	        threadIm.start();

	        try {
	            threadPr.join();
	            threadIm.join();
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }

	        System.out.println("Fin du programme !");
	}

}
