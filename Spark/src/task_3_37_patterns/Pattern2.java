package task_3_37_patterns;
import java.util.Scanner;
public class Pattern2 {
	public static void main(String[] args) {
		 Scanner s = new Scanner(System.in);
		 System.out.println("enter no: ");
		 int x = s.nextInt(); 
		 
		 for(int i=x-1; i>=1;i--) {
			 for (int j=1; j<=x-i; j++) {
				 System.out.print(" ");
			 }
			 for (int k=1; k<=2*i-1;k++) {
				 if(k==1 || k==2*i-1) {
					 System.out.print("$");
				 }
				 else {
					 System.out.print(" ");
				 }
				 for (int u=1; u<=2*i-1;u++)
		 	}
			 System.out.println();
		}
	}
}

