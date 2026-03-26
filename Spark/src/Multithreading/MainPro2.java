package Multithreading;

public class MainPro2 {
	public static void main(String[] args) throws InterruptedException {
		
		Problem2 p1 = new Problem2();
		Problem2 p2= new Problem2();
		
		p1.setName("High");
		p2.setName("Low");
		
		p1.setPriority(Thread.MAX_PRIORITY);
		p2.setPriority(Thread.MIN_PRIORITY);
		
		p1.start();
		p2.start();
	}
}

