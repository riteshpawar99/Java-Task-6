//3. Write a Java program to implement sleep() and join() methods

package Multithreading;

public class Problem3 extends Thread{
	
	@Override
	public void run() {
		try {
			for(int i=0; i<=10; i++) {
				System.out.println("Implementing SLEEP() AND JOIN() methods.");
				Thread.sleep(100);
			}
		} catch(Exception e) {
			System.out.println("Catched...");
		}
	}
}