package EX1;

public class ThreadPair extends Thread {
	 @Override
	    public void run() {
		 for (int i = 0; i <= 20; i += 2) {
	            System.out.println("T1 (pair): " + i);
	            Thread.yield();
	        }
	 }
}
