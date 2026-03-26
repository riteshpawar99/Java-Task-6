package Multithreading;

public class Pro3 extends Thread {
	
	@Override
	public void run() {
		for(int i=0; i<=10; i++)  {
			try {
				System.out.println("Doing MultiThreading");
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}