package exception;

public class Task11 {
	public static void main(String[] args) {
		try {
			checkStock(20, true, true);
		} catch(NegativeStockException | DataMismatchException | SyncFailureException e) {
			System.out.println(e.getMessage());
		}
		
	}
	public static void checkStock(int stock, boolean data, boolean sync) throws NegativeStockException, DataMismatchException, SyncFailureException{
		if(stock < 0) {
			throw new NegativeStockException("Negative stock");
		} else {
			System.out.println("Instock");
		} if(!data) {
			throw new DataMismatchException("Data mismatch");
		} else {
			System.out.println("data matched");
		} if(!sync) {
			throw new SyncFailureException("sync failure");
		} else {
			System.out.println("synced success");
		}
	}

}



class NegativeStockException extends Exception{
	NegativeStockException(String msg){
		super(msg);
	}
}

class DataMismatchException extends Exception{
	DataMismatchException(String msg){
		super(msg);
	}
}

class SyncFailureException extends Exception{
	SyncFailureException(String msg){
		super(msg);
	}
}
