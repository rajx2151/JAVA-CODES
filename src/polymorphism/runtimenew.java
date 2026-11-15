package polymorphism;

public class runtimenew extends runtime{
	@Override
	void fun () {
		
		System.out.println("Hello Java");
		super.fun();
	}
	
	
	public static void main (String args[]) {
		
		runtimenew r =new runtimenew();
		r.fun();
	}
}
