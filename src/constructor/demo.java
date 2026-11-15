package constructor;

public class demo {
String name;
String password;
String email;
char ismarried;
String dob;
String address;
int age;
	
	demo(	String name,
			String password,
			String email,
			char ismarried,
			String dob,
			String address,
			int age){
		
		this.name=name;
		this.password=password;
		this.email=email;
		this.ismarried=ismarried;
		this.dob=dob;
		this.address=address;
		this.age=age;
		show();
		
	}
		void show() {
			
			System.out.println("Name 		-" +name);
			System.out.println("Password 	-" +password);
			System.out.println("Email	    -" +email);
			System.out.println("Ismarried   -" +ismarried);
			System.out.println("DOB 		-" +dob);
			System.out.println("Address	    -" +address);
			System.out.println("Age   	    -" +age);
			System.out.println("======================================");

			
		}


	public static void main (String args[]) {
		
					new demo ("Raj" , "Ruturaj@123" , "rajkumbhar3236@gmail.com" ,  'Y' , "28 may 2005" , "At post charegaon" , 20);
					new demo ("Raj" , "Ruturaj@123" , "rajkumbhar3236@gmail.com" ,  'Y' , "28 may 2005" , "At post charegaon" , 20);
	}
	
}
