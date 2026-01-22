//package exception;
//
//public class Taskk9 {
//	public static void main(String[] args) {
//		try {
//			Money.moneyTransfer(200, true, true);
//		} catch(InsufficientBalanceException | NetworkFailureException | InvalidBeneficiaryException e) {
//			System.out.println(e.getMessage());
//		}
//	}
//
//}
//
//class Money{
//	static int balance = 5000;
//	public static void moneyTransfer(int amount, boolean network, boolean beneficiary) throws InsufficientBalanceException, NetworkFailureException, InvalidBeneficiaryException{
//		if(amount > balance) {
//			throw new InsufficientBalanceException("Insufficient balance");
//		} else {
//			System.out.println("withdraw successfull");
//		} if(!network) {
//			throw new NetworkFailureException("network failure");
//		} else {
//			System.out.println("network connected");
//		} if(!beneficiary) {
//			throw new InvalidBeneficiaryException("invalid beneficiary");
//		} else {
//			System.out.println("correct beneficiary");
//		}
//	}
//}
//class NetworkFailureException extends Exception{
//	NetworkFailureException(String msg){
//		super(msg);
//	}
//}
//
//class InsufficientBalanceException extends Exception{
//	InsufficientBalanceException(String msg){
//		super(msg);
//	}
//}
//class InvalidBeneficiaryException extends Exception{
//	InvalidBeneficiaryException(String msg){
//		super(msg);
//	}
//}