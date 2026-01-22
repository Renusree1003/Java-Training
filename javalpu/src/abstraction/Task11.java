package abstraction;

public class Task11 {
	
	public static void main(String[] args) {

        Ride carRide = new CarRide(10);
        Ride bikeRide = new BikeRide(10);

        carRide.acceptRide();
        System.out.println(carRide.calculateFare());
        carRide.cancelRide();

        bikeRide.acceptRide();
        System.out.println(bikeRide.calculateFare());
        bikeRide.cancelRide();
    }

}

abstract class Ride {

    void acceptRide() {
        System.out.println("Ride accepted");
    }

    void cancelRide() {
        System.out.println("Ride cancelled");
    }

    abstract double calculateFare();
}

class CarRide extends Ride {

    private double distance; 
    private double ratePerKm = 15;

    CarRide(double distance) {
        this.distance = distance;
    }

   
    double calculateFare() {
        return distance * ratePerKm;
    }
}


class BikeRide extends Ride {

    private double distance; 
    private double ratePerKm = 8;

    BikeRide(double distance) {
        this.distance = distance;
    }

    
    double calculateFare() {
        return distance * ratePerKm;
    }
}

