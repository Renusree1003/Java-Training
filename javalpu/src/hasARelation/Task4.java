package hasARelation;

public class Task4 {
	static class Customer{
		private int Number;
		
		public void setNumber(int Number) {
			this.Number = Number;
		}
		
		public int getNumber() {
			return Number;
		}
		
		Customer(int Number){
			this.Number = Number;
		}
		Customer(){
			
		}
	}
	
	static class Account{
		private int Amount;
		public void setAmount(int Amount) {
			this.Amount = Amount;
		}
		public int Amount() {
			return Amount;
		}
		
		Account(int Amount){
			this.Amount = Amount;
		}
		Account(){
			
		}
		
		private Customer c = new Customer();
		public Customer getCustomer() {
			return c;
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account a = new Account();
		a.getCustomer().setNumber(245);
		System.out.println(a.getCustomer().getNumber());

	}

}
