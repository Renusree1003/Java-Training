package exception;

public class Task1 {
	public static void main(String[] args) {
		try {
			checkBalance(10000, 12000);
		} 
		catch(InsufficientBalanceException e) {
			System.out.println(e.getMessage());
		}
	}



public static void checkBalance(int balance, int withdrawAmount) throws InsufficientBalanceException{
	if(balance > withdrawAmount) {
		System.out.println("withdrawal success");
	} else {
		throw new  InsufficientBalanceException("insufficient balance");
	}
}
}
class InsufficientBalanceException extends Exception{
	InsufficientBalanceException(String msg){
		super(msg);
	}
}