package exception;

public class Task5 {
	public static void main(String[] args) {
		try {
			ATM.withdraw(20000, 1234);
		}
		catch(InvalidPinException | InvalidSufficientBalanceException | AtmOutOfCashException e){
			System.out.println(e.getMessage());
		}	
	}
}

class ATM{
	static int atmCash = 30000;
	static int balance = 2000;
	static int cPin = 1234;
	
	public static void withdraw(int amount, int pin) throws InvalidPinException, InvalidSufficientBalanceException, AtmOutOfCashException{
		if(pin != cPin) {
			throw new InvalidPinException("Invalid pin");
		} else {
			System.out.println("correct pin");
		}
		if(amount > balance) {
			throw new InvalidSufficientBalanceException("Insufficient balance");
		}
		else {
			System.out.println("withdraw success");
		}
		if(amount > atmCash) {
			throw new AtmOutOfCashException("insufficient cash");
		}
		System.out.println("cashout success");
	}
}
class InvalidSufficientBalanceException extends Exception{
	InvalidSufficientBalanceException(String msg){
		super(msg);
	}
}

class InvalidPinException extends Exception{
	InvalidPinException(String msg){
		super(msg);
	}
}

class AtmOutOfCashException extends Exception{
	AtmOutOfCashException(String msg){
		super(msg);
	}
}
