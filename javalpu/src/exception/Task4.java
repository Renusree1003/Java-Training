package exception;

public class Task4 {
	public static void main(String[] args) {
		try {
			checkSeats(9, 13);
		} catch (SeatUnavailableException e) {
			System.out.println(e.getMessage());
		}
		
	}
	public static void checkSeats(int availSeats, int requiredSeats) throws SeatUnavailableException{
		if(availSeats > requiredSeats) {
			System.out.println("Seats available");
		} else {
			throw new SeatUnavailableException("seats not available");
		}
	}

}
class SeatUnavailableException extends Exception{
	SeatUnavailableException(String msg){
		super(msg);
	}
}
