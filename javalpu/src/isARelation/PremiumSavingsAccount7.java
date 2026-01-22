package isARelation;

public class PremiumSavingsAccount7 extends SavingsAccount7{
	String extraBenefits;
	PremiumSavingsAccount7(int accno, double balance, double interestRate, String extraBenefits){
		super(accno, balance, interestRate);
		this.extraBenefits = extraBenefits;
	}
	void display() {
		System.out.println(accno);
		System.out.println(balance);
		System.out.println(interestRate);
		System.out.println(extraBenefits);
	}
	public static void main(String[] args) {
		PremiumSavingsAccount7 p = new PremiumSavingsAccount7(101, 2000, 3, "loan");
		p.display();
	}

}
