 package array;
import java.util.Scanner;
public class readthestudentmarks10 {
	
	public static void main (String args[]) {
		
		System.out.println("+++++Here are the 5 Students Marks With There names+++++");
		 Scanner sc =new Scanner (System.in);
		 	 
		 String students[] = new String[5];
		 
		for (int i = 0;i<5;i++) {
			
			System.out.println("Enter the 5 students names  :"+ i);
			 students[i] = sc.nextLine();
		}
		System.out.println("here are the 5 names :");
		
		for (int i = 0; i<5; i++)
		{
		
			System.out.println("The students are :"  +students[i]+ "  Roll NO :" +i);
		}
				
//		for (String name : students) {
//			System.out.println(name);
			
//		}
			}
		
	}


