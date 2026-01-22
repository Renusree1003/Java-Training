package abstraction;

public class Task3 {
	public static void main(String[] args) {
		Vehicle c = new Car();
		Vehicle b = new Bike();
		System.out.println(c.getFuelType());
		System.out.println(b.getFuelType());
	}

}
abstract class Vehicle{
	void start() {
		System.out.println("started");
	}
	void stop() {
		System.out.println("stopped");
	}
	abstract String getFuelType();
}

class Car extends Vehicle{
	String getFuelType() {
		return "Diesel";
	}
}
class Bike extends Vehicle{
	String getFuelType() {
		return "Petrol";
	}
}
