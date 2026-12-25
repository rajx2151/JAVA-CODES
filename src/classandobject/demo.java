package classandobject;

public class demo {
	
	int roll ;
	String name ;
	String collage;
	char gender ;
	long phone ;
	
		public static void main (String args[])
		{
			demo d = new demo();
			System.out.println("=========== Stundet Information ========== ");
			d.name = "Raj";
			d.roll = 10 ; 
			d.collage = "Karmveer Bhaurao Patil Collage Of Engineering Satara";
			d.gender = 'M';
			d.phone = 9767050538L ;
			
			System.out.println("Name     =  "+d.name);
			System.out.println("Roll No.  = "+d.roll);
			System.out.println("Collage   = "+d.collage);
			System.out.println("Gender    = "+d.gender);
			System.out.println("Phone No. = "+d.phone);
			
			
		}
}
