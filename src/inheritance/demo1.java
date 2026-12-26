package inheritance;

public class demo1 {
	String name; 
	int roll;
	String collage;
	
	demo1(String name , int roll , String collage)
	{
		this.name=name;
		this.roll=roll;
		this.collage=collage;
		
	}
	demo1()
	{
		
	}
	
	 void test()
	{
		System.out.println(name);
		System.out.println(roll);
		System.out.println(collage);
	}

}
