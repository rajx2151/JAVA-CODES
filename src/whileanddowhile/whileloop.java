package whileanddowhile;
import java.util.Scanner;
public class whileloop {
public static void main (String args[]) {
	
	// while loop is only use when condition first
	//for stopping the while loop you need to add break; statement
	Scanner sc=new Scanner (System.in);
	System.out.println("Enter the Number Below than 100");
	int name =sc.nextInt();
	
	while(name < 100) {
		
		System.out.println("Your number is below than 100");
		break;
	}
	
	
	}

}
