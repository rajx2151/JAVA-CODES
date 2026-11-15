package inheritance;



public class bank {
		 
	int bankno ; 
	String bankname;
	void show() {
		System.out.println("Bank Number - "+bankno);
		System.out.println("Bank Name   - "+bankname);
	}
	
	
	bank(int bankno , String bankname ){
		
		this.bankno=bankno;
		this.bankname=bankname;
		show();
		
	}
	
	
}




