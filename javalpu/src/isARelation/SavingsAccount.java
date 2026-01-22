package isARelation;

class SavingsAccount extends Task2{
	double interestRate;
	SavingsAccount(int accNo, double balance, double interestRate){
		super(accNo, balance);
		this.interestRate = interestRate;
	}
	double interest() {
		return(balance * interestRate) / 100;
	}
	public static void main(String[] args) {
		SavingsAccount s = new SavingsAccount(202, 4000, 2);
		System.out.println(s.accNo);
		System.out.println(s.balance);
		System.out.println(s.interest());
	}
	
}

