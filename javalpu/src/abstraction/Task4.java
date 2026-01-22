package abstraction;

public class Task4 {
	public static void main(String[] args) {

        Notification email = new EmailNotification();
        Notification sms = new SMSNotification();

        email.sendMessage("sent");
        System.out.println(email.getDeliveryStatus());

        sms.sendMessage("sent....");
        System.out.println(sms.getDeliveryStatus());
	}

}
interface Notification {

    void sendMessage(String message);

    String getDeliveryStatus();
}

class EmailNotification implements Notification {

   
    public void sendMessage(String message) {
        System.out.println("Sending Email: " + message);
    }

    
    public String getDeliveryStatus() {
        return "Email delivered successfully";
    }
}

class SMSNotification implements Notification {

   
    public void sendMessage(String message) {
        System.out.println("Sending SMS: " + message);
    }

    
    public String getDeliveryStatus() {
        return "SMS delivered successfully";
    }
}

