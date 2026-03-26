//2. Demonstrate gerPriority() and setPriority() , currentThread() methods in Java threads.

package Multithreading;

public class Problem2 extends Thread {
	public void run() {
		for(int i=0; i<=11; i++)
			System.out.println(i);
		System.out.println(getName()+" "+getPriority());
	}
}

