package conditional;
import java.util.Scanner;
public class if_condition {
	public static void main (String args[]) {
		Scanner sc =new Scanner(System.in);
//		System.out.println("Hello");
//		if (false) {
//		System.out.println("Hello Raj");
//		System.out.println("Hello World");
//	
//		
//		}
//		
		System.out.println("Enter Your age  : ");
		int age =sc.nextInt();
		
		if (age <=18 && age<=0) {
			System.out.println("You are Underage ");
		}
		
		if (age >=18 && age<=49) {
			System.out.println("You are 18+");
		}
		if (age >=50 && age<=119 ) {
			System.out.println("You are old");
			
		}
		if (age >=120) {
			System.out.println("You are Dead!!");
			
		}
	}
	

}
