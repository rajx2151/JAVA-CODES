package apps;

public class bankapp {

 private	String username ;
private	long accountno;
private	long IFSCcode;
private long bankbalance;
	
	
	
public long getaccountno (long accountno) {
	
	if(accountno==123456789) {
		System.out.println("Your Username is RAJ KUMBHAR");
		}
	else{System.out.println("Invalid Account Number");}
	return accountno;
}

public void setaccountno(long accountno) {
	
	this.accountno=accountno;
	
}
	

	
}
