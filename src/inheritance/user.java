package inheritance;

public class user {
		
	int userid;
	
	String username;
	
	String androidversion;
	
	user (int userid, String username,String androidversion ,int facebookid ,String facebookname,String whatsappid){
		
		this.userid=userid;
		this.username=username;
		this.androidversion=androidversion;
		 
		
	}
	
	
	void output() {
		
	System.out.println("Userid            ="  +userid);
	System.out.println("username          ="  +username);
	System.out.println("androidversion    ="  +androidversion);
//	System.out.println("facebook id       ="  +facebookid);
//	System.out.println("FB name   		  ="  +facebookname);
//	System.out.println("WA NAME           ="  +whatsappid);
		
	}
	
	
	
	
}
