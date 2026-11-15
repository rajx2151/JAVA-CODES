package apps;
import java.util.*;
public class movieticketbookingapp {
public static void main (String args[]) {
	Scanner sc =new Scanner (System.in);
	
	System.out.println("########################################################");
	System.out.println("############ MOVIE TICKET BOOKING APP ##################");
	
	System.out.println("CHOOSE MOVIE NUMBER ");
	System.out.println("1. MOVIE 1 ");
	System.out.println("2. MOVIE 2 ");
	System.out.println("3. MOVIE 3 ");
	int movie = sc.nextInt();
	
	
	switch(movie) {
	case 1 : System.out.println("You Choose MOVIE 1");
	
	if (movie == 1) {
		int ticketprice = 50 ;
		 System.out.println("The Ticket Price is "+ticketprice);
		System.out.println("Enter Ticket Quantity");
		int no = sc.nextInt();
		int total = ticketprice * no ;
		System.out.println("You choose "+ no + "Tickets");
		System.out.println("Your Total Bill is "+total+" Rupees.");
		} else {
			System.out.println("Invalid Input");
		}
	break;
	
	
	
	
	case 2 : System.out.println("You Choose MOVIE 2");
	if (movie == 2) {
		int ticketprice = 75 ;
		 System.out.println("The Ticket Price is "+ticketprice);
		System.out.println("Enter Ticket Quantity");
		int no = sc.nextInt();
		int total = ticketprice * no ;
		System.out.println("You choose "+ no + "Tickets");
		System.out.println("Your Total Bill is "+total+" Rupees.");
		} else {
			System.out.println("Invalid Input");
		}
	break;
	
	
	
	
	
	case 3 : System.out.println("You Choose MOVIE 3");
	if (movie == 3) {
		int ticketprice = 100 ;
		 System.out.println("The Ticket Price is "+ticketprice);
		System.out.println("Enter Ticket Quantity");
		int no = sc.nextInt();
		int total = ticketprice * no ;
		System.out.println("You choose "+ no + "Tickets");
		System.out.println("Your Total Bill is "+total+" Rupees.");
		} else {
			System.out.println("Invalid Input");
		}
	break;
	default : System.out.println("You Choose Wrong Movie Number Please Rerun the Program");
	
	}
	
	
	
}
	
}
