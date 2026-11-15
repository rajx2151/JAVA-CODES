package classandobject;

public class studentname {

	int id ;
	String name;
	String dob;
	String address;
	char division;
	
	public static void main (String args[]) {
		
		studentname s1 =new studentname();
		s1.id= 1;
		s1.name ="Raj";
		s1.dob ="28 may 2005";
		s1.address ="At post Charegaon";
		s1.division = 'A';
		
		System.out.println(s1.id);
		System.out.println(s1.name);
		System.out.println(s1.dob);
		System.out.println(s1.address);
		System.out.println(s1.division);
		
		System.out.println("==============================================================");
		studentname s2 =new studentname();
		s2.id= 1;
		s2.name ="rutuja";
		s2.dob ="5 july 2007";
		s2.address ="At post Charegaon";
		s2.division = 'A';
		
		System.out.println(s2.id);
		System.out.println(s2.name);
		System.out.println(s2.dob);
		System.out.println(s2.address);
		System.out.println(s2.division);
		
		
	}
	
}
