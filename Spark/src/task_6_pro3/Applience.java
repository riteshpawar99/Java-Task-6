package task_6_pro3;

public abstract class Applience {
	String brand;
	double pcons;
	
	public Applience(String brand, double pcons) {
		super();
		this.brand = brand;
		this.pcons = pcons;
	}

	abstract void turnOn();
}
class WasingMachine extends Applience{
	
	public WasingMachine(String brand, double pcons) {
		super(brand, pcons);
	}
	void turnOn() {
		System.out.println(brand);
		System.out.println(pcons);
	}
}
class Refrigerator extends Applience{

	public Refrigerator(String brand, double pcons) {
		super(brand, pcons);
	}
	void turnOn() {
		System.out.println(brand);
		System.out.println(pcons);
	}
}
class Microwave extends Applience{
	public Microwave(String brand, double pcons) {
		super(brand, pcons);
	}
	void turnOn() {
		System.out.println(brand);
		System.out.println(pcons);
	}
	public static void main(String[] args) {

	        Applience wm = new WasingMachine("LG", 500);
	        Applience ref = new Refrigerator("Samsung", 300);
	        Applience mw = new Microwave("IFB", 1200);
	        wm.turnOn();
	        System.out.println();
	        ref.turnOn();
	        System.out.println();
	        mw.turnOn();
	    }
}
