package Multithreading;

public class MainPro3 {
	public static void main(String[] args) throws InterruptedException {
		
		Problem3 p1 = new Problem3();
		Pro3 p2 = new Pro3();
		
		p1.start();
		p1.join();
		
		p2.start();
	}
}
