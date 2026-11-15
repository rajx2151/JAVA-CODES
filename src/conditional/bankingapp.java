package conditional;
import java.util.*;
public class bankingapp {


	public static void main(String args[]) {
	Scanner sc=new Scanner (System.in);
	//Banking app
	// deposit withdraw check balance exit
	System.out.println("Enter your choice :");
	System.out.println("Choice 1 : deposit");
	System.out.println("Choice 2 : withdraw");
	System.out.println("Choice 3 : check balance");
	System.out.println("Choice 4 : exit");
	int choice = sc.nextInt();
	double	balance = 100000 ;
	if (choice == 1) {
		System.out.println("You choose deposit");
		
		System.out.println("enter amount to deposit ");
		double addedbalance =sc.nextDouble();
		double deposited_balace = balance + addedbalance ;
		System.out.println("Your Current Balance is : "+deposited_balace);
	}
	else if (choice ==2) {
		System.out.println("You choose Withdraw");
		
		System.out.println("Enter the amout to withdraw :");
		double withdraw = sc.nextDouble();
		double withdrawbalance = balance - withdraw ;
		System.out.println("Your current balance is  : "+ withdrawbalance);
	}
	else if (choice == 3) {
		System.out.println("You choose Check balance "+"Type any key to check the ballance!!");
		String ok = sc.next();
		
		if ( true) {
			System.out.println(balance);
		}
			else {
				System.out.println("Invald input");
				
			}
		
		}
	else if (choice ==3) {
		System.out.println("Thank you for using our application!!");
			}
	else {
		System.out.println("Invalid Input");
	}
		}
	 		
	}

