package conditional;
import java.util.Scanner;
public class usernamelength {
	public static void main(String args[]) {
		Scanner sc=new Scanner (System.in);
		
		System.out.println("Enter your Username");
		String username =sc.nextLine();
		
		if (username.length() < 5 ) {
			System.out.println("Invalid Username");
		}
		
		if (username.length()  > 5 ) {
			System.out.println("Valid Username");
		}
		System.out.println("Ener your Password");
			String password = sc.nextLine();
			
			if (password.length() < 8) {
				System.out.println("Your Password is too short");
				
				
			}
			if (password.length() >= 8) {
				System.out.println("Your password in ok ");
			}
			
	}
	
}
