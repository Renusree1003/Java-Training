
package Encapsulation;

public class Task8 {
	private double balance;
	public Task8(double initBal) {
		balance = initBal;
	}
	
	public void withdraw(double amount) {
		if(amount < 0) {
			System.out.println("invalid amount");
		} else if(balance - amount < 15000) {
			System.out.println("min balance should be 15000");
		} else {
			balance -= amount;
			System.out.println("withdraw successful " + amount);
		}
	}
	public double getBalance() {
		return balance;
	}
	public static void main(String[] args) {
		Task8 acc = new Task8(30000);
		acc.withdraw(3000);
		
	}

}
