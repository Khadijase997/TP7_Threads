package EX3;

public class MainEX3 {

	public static void main(String[] args) {
		Thread t1 = new Thread(new PrimeTask(1, 249), "T1(1-249)");
        Thread t2 = new Thread(new PrimeTask(250, 499), "T2(250-499)");
        Thread t3 = new Thread(new PrimeTask(500, 749), "T3(500-749)");
        Thread t4 = new Thread(new PrimeTask(750, 999), "T4(750-999)");

        t1.start(); t2.start(); t3.start(); t4.start();

        try {
            t1.join(); t2.join(); t3.join(); t4.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Main: tous les threads de calcul sont terminés.");
    }

    static class PrimeTask implements Runnable {
        private final int from, to;
        PrimeTask(int from, int to) { this.from = from; this.to = to; }

        @Override
        public void run() {
            for (int n = Math.max(2, from); n <= to; n++) {
                if (isPrime(n)) {
                    System.out.println(Thread.currentThread().getName() + " -> " + n);
                }
            }
        }

        private boolean isPrime(int n) {
            if (n <= 1) return false;
            if (n <= 3) return true;
            if (n % 2 == 0) return n == 2;
            int r = (int) Math.sqrt(n);
            for (int i = 3; i <= r; i += 2) {
                if (n % i == 0) return false;
            }
            return true;
        }

	}

}
