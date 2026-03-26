package Assignment_8;

public class Array {
	
	public static void main(String[] args) {
	int[]arr = {10,20,30};
		try {
			System.out.println("Array:"+arr[10]);
		}
		catch(ArrayIndexOutOfBoundsException e){
			System.err.println(e);
			
		}
		finally {
			System.out.println("yeahh");
		}
		
	}

}
