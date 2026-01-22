package exception;

public class Task3 {
	public static void main(String[] args) {
		try {
			checkQuantity(10, 12);
		} catch(OutOfStockException e) {
			System.out.println(e.getMessage());
		}
		
	}
	public static void checkQuantity(int availQuantity, int quantity) throws OutOfStockException{
		if(availQuantity > quantity) {
			System.out.println("Available");
		} else {
			throw new OutOfStockException("Out of stock");
		}
	}

}

class OutOfStockException extends Exception{
	OutOfStockException(String msg){
		super(msg);
	}
}
