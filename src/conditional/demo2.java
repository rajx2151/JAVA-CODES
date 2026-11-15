package conditional;

public class demo2 {

	
	String name;
	String address;
	String dob;
	long no;
	
	
	demo2(String name,
	String address,
	String dob,
	long no){
		
	this.name=name;
	this.address=address;
	this.dob=dob;
	this.no=no;
	raj();
	}
	 
	void raj() {
		
		System.out.println("Nmae -"+name);
		System.out.println("address -"+address);
		System.out.println("DOB -"+dob);
		System.out.println("Phone No -"+no);
		System.out.println("==========================================================");

		
	}
	
	public static void main (String args[]) {
		
		new demo2 ("Raj", "At post Charegaon" , "28 may 2005" , 9767050538L);
		new demo2 ("Raj", "At post Charegaon" , "28 may 2005" , 9767050538L);
		
		
		
	}
}
