package abstraction;

public class Task7 {
	public static void main(String[] args) {

        Connectable tv = new SmartTV();
        Connectable speaker = new SmartSpeaker();

        tv.connect();
        System.out.println("TV Status: " + tv.getConnectionStatus());

        speaker.connect();
        System.out.println("Speaker Status: " + speaker.getConnectionStatus());

        tv.disconnect();
        speaker.disconnect();
    }

}
interface Connectable {

    void connect();

    void disconnect();

    String getConnectionStatus();
}


class SmartTV implements Connectable {

    private boolean connected = false;

   
    public void connect() {
        connected = true;
        System.out.println("TV connected");
    }

    
    public void disconnect() {
        connected = false;
        System.out.println("TV disconnected");
    }

    
    public String getConnectionStatus() {
        return connected ? "Connected" : "Disconnected";
    }
}

class SmartSpeaker implements Connectable {

    private boolean connected = false;

    
    public void connect() {
        connected = true;
        System.out.println("Smart Speaker connected to WiFi");
    }

    
    public void disconnect() {
        connected = false;
        System.out.println("Smart Speaker disconnected from WiFi");
    }

    
    public String getConnectionStatus() {
        return connected ? "Connected" : "Disconnected";
    }
}


