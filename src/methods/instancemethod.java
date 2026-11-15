package methods;

public class instancemethod {

	int no ;
	String name;
	char gender ;
	
	
	String names() {
		System.out.println("Hello I'm Raj");
		return name;
	}
	
	public static void main(String args[]) {
		
		instancemethod a =new instancemethod();
		
		 a.no = 10;
		 a.name ="Raj";
		 a.gender ='M';
		 System.out.println(a.no);
		 a.names();
		 
		 

		
	}
	
	
}
