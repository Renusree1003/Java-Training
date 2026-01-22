package operators;

public class Task5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean phy = true;
		int att = 70;
		int time = 30;
		boolean admin = true;
		
		boolean extra = (att > 65 || phy) && admin;
		
		int etime = extra ? time+=30 : time;
		System.out.println(etime);

	}

}
