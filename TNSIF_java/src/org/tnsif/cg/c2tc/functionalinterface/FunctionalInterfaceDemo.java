package org.tnsif.cg.c2tc.functionalinterface;

@FunctionalInterface
interface Notification
{
	void notifyUser(String message);
}

class EmailNotification implements Notification
{
	@Override
	public void notifyUser(String message) {
		System.out.println("send mail :"+message);	
	}
	
}
class SMSNotification implements Notification
{
	@Override
	public void notifyUser(String message) {
		
		System.out.println("send sms :"+message);
	}
	
}

public class FunctionalInterfaceDemo {

	public static void main(String[] args) {
		Notification email=new EmailNotification();
		
		email.notifyUser("meeting at 10am");
		
		
		SMSNotification sms=new SMSNotification();
		sms.notifyUser("assignment uploaded");
			
		
		

	}


	
}
