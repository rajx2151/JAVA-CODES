package Javabasics;

public class array {

	public static void main (String args[]) {
		//we are using the array
		//syntax -  datatype variablename [] =new datatype[size]
		//size of an array depensd upon its datatype
		// int max size
		//long max size
//		
		int marks [] = new int [ 50];
	
//		//array has indexing 
//		//its start from 0 
//		//its is end-1
		marks[0]=455;
		marks[1]=656;
		marks[5]=32;
		marks[49]=45526;
		
		System.out.println(marks[5]);
		
		String city[] =new String [3];
		city[0]="pune";
		city[1]="satara";
		city[2]="sangli";
		
//		System.out.println(city[0]);
//		System.out.println(city[1]);
//		System.out.println(city[2]);

		//for this we are using the for each loop
		for (String name:city) {
			System.out.println(name);
		}
		
		
		//for each loop -
		for( int i=1;i<=10;i++ )
		{
			System.out.println("I'm the best Trader and Coder also :"+i);
		}
		
	}
	
}
