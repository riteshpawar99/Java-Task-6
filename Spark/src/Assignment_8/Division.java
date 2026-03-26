package Assignment_8;

import java.util.Scanner;

public class Division {
public static void main(String[] args) {
	try {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		System.out.println("Division = "+(a/b));
	}
	catch(Exception e) {
		System.out.println(e);
	}
	finally {
		System.out.println("rest of the code");
	}
}
}
