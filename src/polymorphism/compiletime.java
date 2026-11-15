package polymorphism;

public class compiletime {

	//ITS ALSO CALLED AD METHOD OVERLOADING
	
	//A same method with different parametes is called as method overloading
	//it came diff parameters
	//it can be  change in parameters
	//it can be datatypes
	
	
	
	//e.g :-
	
	void add(String name ,int rollno ,long phonenumber) {
		
		System.out.println("1st");
	}
		
		void add( int rollno ,long phonenumber ,String name) {
			
			System.out.println("2nd");
		}
		
		void add (String personname ,int ROLLNO ,long PHONENUMBER ,double MARKS) {
			

			System.out.println("3rd");
			
		}
	}

