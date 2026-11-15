package Javabasics;
import java.util.Scanner;
public class revisionpart1 {
	public static void main (String args[]) {
		Scanner sc=new Scanner(System.in);
//	    System.out.println("Whats is your name?");
//
//	String a;
//	    a= sc.nextLine();
//	    
//	    System.out.println("Whats is your gender?");
//
//	    char b ;
//	    b=sc.next().charAt(0);
//	    System.out.println("Here is your data");
//
//	    
//	    System.out.println("Your name is -"+a);
//	    System.out.println("Your gender is -"+b);
	    
    System.out.println("enter the value of a");
    int a=sc.nextInt();
	    System.out.println("enter the value of b");

	   int b=sc.nextInt();
	// String c=	   (a<b)?"a is bigger":"b is bigger";
	   String c=	(a>b)?"a is bigger":"b is bigger";


	   System.out.println(c);

	
	}
}
