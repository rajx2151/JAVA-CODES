package inheritance;

public class demo2 extends demo1 {
		
	demo2(String name , int roll , String collage) 
	{
		super(name,roll,collage);
		
	}
	demo2 (){
//		//super("rex",11,"Not to Say");
//		this.name=name;
//		this.roll=roll;
//		this.collage=collage;
}
	public static void main (String args[])
	{
		demo2 d2 = new demo2("rex",2151,"Not to Say");
				d2.test();
	}

}
