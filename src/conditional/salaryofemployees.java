package conditional;
	import java.util.Scanner;
public class salaryofemployees {
	public static void main(String args[]) {
		Scanner sc =new Scanner (System.in);
		System.out.println("For getting salary + bonus info. Enter you Experice :");
		System.out.println("The Max Experience is 15 years");

		int exp =sc.nextInt();
		
		if (exp <= 15) {
			
			double expsalary = 45000 ;
		double bonus =5000;
	
		double salary_bonus = expsalary + bonus ;
			
		System.out.println("Your salary is : " +expsalary + " Bonus :" + +bonus);
		System.out.println("Your total Salary is : "+ salary_bonus);
		}
		 else if (exp >= 10 && exp <= 14) {
			
			double expsalary = 34000 ;
		double bonus =3000;
	
		double salary_bonus = expsalary + bonus ;
			
		System.out.println("Your salary is : " +expsalary + " Bonus :" + +bonus);
		System.out.println("Your total Salary is : "+ salary_bonus);
		
		 }
		 else if (exp >= 5 && exp <= 9) {
			
				
				double expsalary = 24000 ;
			double bonus =2000;
		
			double salary_bonus = expsalary + bonus ;
				
				System.out.println("Your salary is : " +expsalary + " Bonus :" + +bonus);
				System.out.println("Your total Salary is : "+ salary_bonus);
				

			}
		 else if (exp >= 2 &&  exp <= 4) {
			 
				double expsalary = 11000 ;
			double bonus =1000;
		
			double salary_bonus = expsalary + bonus ;
				
			System.out.println("Your salary is : " +expsalary + " Bonus :" + +bonus);
			System.out.println("Your total Salary is : "+ salary_bonus);
			}
		 else if (exp >= 0 && exp <= 1) {
			 
				double expsalary = 8000 ;
			double bonus =0;
		
			double salary_bonus = expsalary + bonus ;
				
			System.out.println("Your salary is : " +expsalary + " Bonus :" + +bonus);
			System.out.println("Your total Salary is : "+ salary_bonus);
				System.out.println("Unfortunatly you don't complete minimun criteria of experince in our company so you don't have Bonus");
			}
		
		 else {
			 System.out.println("Invalid Experice");
		 }
		
		
		
	}
}
