package Assignment_8;

import java.util.Scanner;

public class Number {
	public static void main(String[] args) {
		Scanner ac = new Scanner(System.in); 
		try {
			System.out.println("String");
			String input = ac.nextLine();
			
			int we = Integer.parseInt(input);
			System.out.println(we);
			
			
		}
		catch(NumberFormatException e) {
			System.err.println(e);
		}
		finally {
			System.out.println("yupppppp");
		}
	}

}
