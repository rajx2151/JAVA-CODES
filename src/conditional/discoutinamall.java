package conditional;
import java.util.*;
public class discoutinamall {
	public static void main(String args[] ) {
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter the Shopping Price in Our mall for Collecting the Discount");
		int price = sc.nextInt();
		
		if(price >= 10000) {
			double  discounted_price =  price * 0.10 ;
			double payable_amount = price - discounted_price;
			System.out.println("You are ggeting 10% discount  :"+ discounted_price);
			System.out.println("Net payable Amount  :"+ payable_amount);
		}
		else if (price >=5000) {
			double  discounted_price =  price * 0.05 ;
			double payable_amount = price - discounted_price;

			System.out.println("You are ggeting 5% discount  :"+ discounted_price);
			System.out.println("Net payable Amount  :"+ payable_amount);

		}
		else if (price >=2000) {
			double  discounted_price =  price * 0.02 ;
			double payable_amount = price - discounted_price;

			System.out.println("You are ggeting 2% discount  :"+ discounted_price);
			System.out.println("Net payable Amount  :"+ payable_amount);

		}
		else if (price <2000) {
			System.out.println("You are Getting no Discount");
		}
	}
}
