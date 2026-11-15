package apps;
import java.util.*;
public class movieappusingconstuctorandlocalvariavle {
	int movieno ;
	String name ;
	String moviename ;
	int quantity ;
	double price ;
	int total ;
	String address ;
	
	
	
	movieappusingconstuctorandlocalvariavle(int movieno ,String name ,
											String moviename ,
											int quantity ,
											double price ,
											int total ,
											String address  ){
		this.movieno=movieno;
		this.name=name;
		this.moviename=moviename;
		this.quantity=quantity;
		this.price=price;
		this.total=total;
		this.address=address;
	
		
	}
	
	public static void main (String args[]) {
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Movie 1");
		System.out.println("Movie 2");
		System.out.println("Movie 3");
		System.out.println("Enter the Movie Number");
		int no =sc.nextInt();
		
		System.out.println("Enter the ticket quantity");
		int quantity =sc.nextInt();
		
		System.out.println("Enter the address");
		String address =sc.nextLine();
		sc.next();
			
		
		switch (no) {
		  
		case  1 : System.out.println("movie 1");
					double price = 20 ;
					
					if (no == 1) {
						
					}
		}
		
	}
	
}
