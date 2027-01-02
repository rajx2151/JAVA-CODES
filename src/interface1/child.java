package interface1;

public class child implements demo {
//	int a =10;
//	int b =10;
	@Override
	public void pay(int a ,int b) {
	
		int	c = a + b ;
		System.out.println(c);
	}

	@Override
	public void upi() {
		
	}
	
	public static void main (String args[])
	{
		child c1 =new child();
		
		int a =10 ;
		int b =10 ;
		c1.pay(a,b);
	}
}
