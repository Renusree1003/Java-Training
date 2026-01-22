package interface1;

abstract public class Car {
	private int seats;
	private boolean isSedan;
	
	public void setSeats(int seats) {
		this.seats = seats;
	}

	public void setSedan(boolean isSedan) {
		this.isSedan = isSedan;
	}

	public boolean getIsSedan() {
		return isSedan;
	}
	
	public int getSeats() {
		return seats;
	}
	
	abstract int getMileage(int a);
	

}
