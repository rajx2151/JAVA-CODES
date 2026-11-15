package transferstatement;
import java.util.*;
public class switchstatement {
public static void main (String args[]) {
	
	Scanner sc =new Scanner (System.in);
	
	System.out.print("Enter the day form 1 to 7  :");
	int day =sc.nextInt();
	
	
	switch(day) {
	case 1 -> System.out.println("Sunday");
	case 2 -> System.out.println("Monday");
	case 3 -> System.out.println("tuesday");
	case 4 -> System.out.println("wednesday");
	case 5 -> System.out.println("thursday");
	case 6 -> System.out.println("friday");
	case 7 -> System.out.println("saturday");
	default -> System.out.println("Unkown Day");
	
	}
	
}
}
