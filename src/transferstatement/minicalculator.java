package transferstatement;
import java.util.*;
public class minicalculator {
	
	public static void main(String args[]) {
		
	
Scanner sc=new Scanner (System.in);
	

	System.out.println("Enter the First Number");
		int num1 = sc.nextInt();
	System.out.println("Enter the Second Number");
		int num2 = sc.nextInt();
	System.out.println("Enter the Operators + , - , * , /");
		char operator = sc.next().charAt (0);
		int result = 0 ;
		
			switch (operator) {
		
		case '+': result = num1 + num2 ;
		break;
		case '-': result = num1 - num2 ;
		break;
		case '*': result = num1 * num2 ;
		break;
		case '/': result = num1 / num2 ;
		break;

		default : System.out.println("0");
		}
	
			System.out.println( "= " +result);
	
	

	
}
}