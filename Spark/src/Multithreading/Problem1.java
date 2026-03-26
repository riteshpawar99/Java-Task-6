//1. Write a program to print "Good morning" and "Welcome" continuously on the screen in
//Java using threads.
package Multithreading;

public class Problem1 extends Thread {
	
	@Override
	public void run() {
		try  {
			while (true) {
				System.out.println("Good Morning...");
				Thread.sleep(500);
			}
		} catch (InterruptedException e) {
			System.out.println("GoodMorningThread interrupted.");
		}
		}
		
	static class Welcome extends Thread {
		
		@Override
		public void run() {
			try {
				for(int i=0; i>=0; i++) {
			System.out.println("Welcome...");
				Thread.sleep(500);
			}
			}catch (InterruptedException e) {
				e.printStackTrace();
			}
			}
		}
	
	public static void main(String[] args) {
		
		Problem1 t1 = new Problem1();
		Welcome t2 = new Welcome();

		t1.start();
		t2.start();
	}
}

