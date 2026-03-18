package task_6_pro2;

public abstract class Animal {
	
	abstract void sound();

}	

class Dog extends Animal{

	void sound() {
		System.out.println("Dogs barks.");
	}
}

 class Cat extends Dog{

	 void disp() {
		System.out.println("Cats Meow.");
	}
}

class Cow extends Cat{
	
	 void display() {
		System.out.println("Cow moooo");
	}
}

