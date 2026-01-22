package operators;

public class Task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	int bal = 500;
	int amount = 300;
	boolean active = true;
	
	boolean withDrawal = (bal > 0 && active && amount <= bal);
	System.out.println(withDrawal ? "allow" : "deny");
	
	bal -= amount;
	System.out.println(bal);
			

	}

}
