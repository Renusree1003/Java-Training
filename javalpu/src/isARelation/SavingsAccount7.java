package isARelation;

public class SavingsAccount7 extends Acount7{
	double interestRate;
	SavingsAccount7(int accno, double balance, double interestRate){
		super(accno, balance);
		this.interestRate = interestRate;
	}
	double Interest() {
		return (balance * interestRate) / 100;
	}

}
