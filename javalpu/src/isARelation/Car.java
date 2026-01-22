package isARelation;

public class Car extends Vehicle{
	int doors;
	String brand;
	Car(double speed, String fuel, int doors, String brand){
		super(speed, fuel);
		this.doors = doors;
		this.brand = brand;
		
	}
	public static void main(String[] args) {
		Car c = new Car(90.0, "petrol", 4, "BMW");
		System.out.println(c.speed);
		System.out.println(c.fuel);
		System.out.println(c.doors);
		System.out.println(c.brand);
	}
	

}
