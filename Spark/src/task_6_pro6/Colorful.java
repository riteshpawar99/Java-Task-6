package task_6_pro6;

class Colorful implements Shape {
	
	  void fillColor() {
	}

	 @Override
	 public void draw() {
		 System.out.println("Circle is drawn");
	 }

	 @Override
	 public void calArea(  ) {
		System.out.println("346366");
	 }
	 
	 public static void main(String[] args) {
			
		Shape s = new Colorful();
		s.draw();
		s.calArea();
		 
	}
}
