package EX1;

public class ThreadImpair extends Thread {
	 @Override
	    public void run() {
	      
	        for (int i = 1; i <= 19; i += 2) {
	            System.out.println("T2 (impair): " + i);
	            
	          
	            Thread.yield();
	        }
	 }

}
