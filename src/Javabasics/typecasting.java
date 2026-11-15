package Javabasics;

public class typecasting {

	public static void main (String args[])
	{
		    //Typecasting has 2 types Imlicit and Explicit
		//typecating means fitting the one datatype to another larger memory size datatype
		//Implicit - byte---short---int---long---float---double
		//explicit -double---float---long---int---shoet---byte
		//it depend upon the size
		//data not lost at any chance
		//it will done by the compiler /compile allow it to compile 
		//E.g:-
		//Implicit:-
		byte a = 100; //1
		short b = a;  //2
		int c = b;    //4
		long d =c;    //8
		float e= d;		//4
		double f= e;	//8
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(e);
		System.out.println(f);
		
		//Explicit:-
		//compiler only allow when user /programmer allow it
		//it has the seprate syntax
		//the data may be lost
		//data will lost upon its meomory size 
		//E.g:-
		double A=1515.666;
		float B= (float)A;
		long C=(long)B;
		int D = (int)C;
		short E = (short)D;
		byte F= (byte)E;
		System.out.println(A);
		System.out.println(B);
		System.out.println(C);
		System.out.println(D);
		System.out.println(E);
		System.out.println(F);
		
		
		//char contain all datatypes  values except boolean value
		char z = 1000;
		int x =z ;
		
		
		
		
		//Boolean only convert into  string value
		
		
	}
}
