package conditional;
import java.util.Scanner;
public class ifelse_condition {
		public static void main(String args[]) {
			Scanner sc = new Scanner (System.in);
			
			System.out.println("Enter your Age :");
			int age =sc.nextInt();
			
			if (age >= 18) {
				System.out.println("You are Eligible For Driving License");
			}
			else {
				System.out.println("Your are Not Eligible for Driving License");
			}
		}
		
}
