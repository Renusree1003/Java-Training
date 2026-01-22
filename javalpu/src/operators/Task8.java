package operators;

public class Task8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int score = 110;
		boolean levelc= true;
		boolean cheat = false;
		
		boolean bonus = (score > 100 && levelc) && !cheat;
		
		System.out.println(bonus ? "eligible" : "not eligible");
		
		score = bonus ? score += 10 : 0;
		System.out.println(score);
	}

}
