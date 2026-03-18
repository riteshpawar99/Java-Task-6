package task_6_pro4;

public interface Animal {
	
	void makeSound();
	void eat();
}
 class Dog implements Animal{
	
	public void makeSound() {
		System.out.println("Dog Barks");
	}	
	
	public void eat() { 
		System.out.println("Dog eating Hotdog");
	}
}
 class Cat implements Animal{
	public void makeSound() {
		System.out.println("CAt MEows!!");
	}
	
	public void eat() {
		System.out.println("Cat eating Rat");
	}
	
	public static void main(String[] args) {
		
		Animal a  = new Dog(); 
		a.makeSound();
		a.eat();
		Animal b = new Cat();
		a.makeSound();
		b.eat();
	}
}
