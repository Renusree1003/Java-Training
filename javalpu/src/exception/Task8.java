package exception;

public class Task8 {
	public static void main(String[] args) {
		try {
			Order.checkOrder("abcd", true, "hyd");
		} catch (InvalidCouponException | GatewayTimeoutException | AddressNotFoundException e) {
			System.out.println(e.getMessage());
		}
	}

}
class Order{
	public static void checkOrder(String code, boolean time, String address) throws InvalidCouponException, GatewayTimeoutException, AddressNotFoundException{
		if(code != "abcd") {
			throw new InvalidCouponException("invalid coupon code");
		} else {
			System.out.println("correct code");
		} if(!time) {
			throw new GatewayTimeoutException("timeout");
		} else {
			System.out.println("logged in");
		} if(address != "hyd") {
			throw new AddressNotFoundException("invalid address");
		} else {
			System.out.println("correct address");
		}
		
	}
}
class InvalidCouponException extends Exception{
	InvalidCouponException(String msg){
		super(msg);
	}
}

class GatewayTimeoutException extends Exception{
	GatewayTimeoutException(String msg){
		super(msg);
	}
}
class AddressNotFoundException extends Exception{
	AddressNotFoundException(String msg){
		super(msg);
	}
}