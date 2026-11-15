package constructor;

public class constructor {

	int rollno;
	String name;		//static  variable
	String address;
	String subject;
	
	constructor (int rollno , String name , String address ,String subject  ) {
		
		this.rollno =rollno ;
		this.name=name;				
		this.address=address;
		this.subject=subject;	
		show();
	}
	
	void show() {
		System.out.println("Roll NO. :- "+rollno);
		System.out.println("Name	 :- "+name);
		System.out.println("Address	 :- "+address);
		System.out.println("Subject	 :- "+subject);
		System.out.println("==========================");
		
	}
	 public static void main (String args[]) {
		 
		 
		 new constructor(1 , "raj" , "charegaon" , "Java");
		
		 new constructor(2 , "rutuja","charegaon","pharmacy");
		
		 
	
	 }
}
