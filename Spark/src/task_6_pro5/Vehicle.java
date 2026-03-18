package task_6_pro5;

public interface Vehicle {
	
	default void startEngine() {
		System.out.println("Engine Started.");
	}
}
class Car implements Vehicle{
	
	@Override
	public void startEngine() {

		System.out.println("CAr is Running...");
	}
	
	public static void main(String[] args) {
		
		Vehicle v = new Car();
		v.startEngine();
	}
}


