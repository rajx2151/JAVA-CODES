package Javabasics;
import java.util.Scanner;
public class scannerclass {
     public static void main (String args[]) {
    	 Scanner sc=new Scanner (System.in);
	System.out.println("enter your name        :");
	String name=sc.nextLine();

	System.out.println("enter your birth date  :");
	String birth= sc.nextLine();
	
	System.out.println("enter your Roll No.    :");
	int roll= sc.nextInt();
	

	
	System.out.println("enter your collage name:");
	String collage=sc.nextLine();
	sc.nextLine();
	
	System.out.println("enter your division (A/B)   :");
	char division=sc.next().charAt(0);

	System.out.println("enter your Gender (M/F)     :");
	char gender=sc.next().charAt(0);


	System.out.println("enter your phone No.   :");
	long phone=sc.nextLong();

    System.out.println(" ======Your personal Data======");
    System.out.println("Your Name is         :"+name);
    System.out.println("Your birth date is   :"+birth);
    System.out.println("Your roll NO. is     :"+roll);
    System.out.println("Your  Collage Name is:"+collage);
    System.out.println("Your Divison is      :"+division);

    System.out.println("Your gender is       :"+gender);

    System.out.println("Your Phone Number is :"+phone);
    
    System.out.println("Your Computer was Hacked");
      


	
	
	
}

		
	 }
