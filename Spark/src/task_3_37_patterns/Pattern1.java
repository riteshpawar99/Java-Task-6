package task_3_37_patterns;
import java.util.Scanner;
public class Pattern1 {

	public static void main(String[] args) {
		 Scanner s = new Scanner(System.in);
		 System.out.println("enter no: ");
		 int x = s.nextInt(); 
		for(int i=0; i<x;i++) {
			for (int j=0;j<=i;j++) {
			System.out.print("   * ");
		}
		System.out.println();
	}
	}
}
