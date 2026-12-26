package inheritance;

public class demo3 extends demo1{
		demo3(String name , int roll , String collage)
		{
			super(name,roll,collage);
		}
	
		public static void main (String args[])
		{
			demo3 d3 =new demo3("Rex",2151,"No Words to say");
			d3.test();
		}
}

