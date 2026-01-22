package Encapsulation;

public class Task2 {
	private double balance;
	
	public Task2(double initBal) {
		if(initBal >= 0) {
			balance = initBal;
		}
	}
	public void deposit(double amount) {
		if(amount>0) { 
		balance += amount;
		System.out.println("balance is " + amount);
		}else {
			System.out.println("Invalid amount");
		}
	} 
	public double getBalance(){
		return balance;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Task2 b = new Task2(10000);
		
		System.out.println(b.getBalance());

	}

}
