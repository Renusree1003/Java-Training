package operators;

public class Task6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int speed = 70;
		int speedl = 60;
		boolean emer = false;
		int pen = 0;
		
		
		boolean fine = (speed > speedl) && !emer;
		
		 pen = fine ? pen += 1000 : 0;
		 System.out.println(pen);
		
		
		

	}

}
