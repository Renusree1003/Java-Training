package abstraction;

public class Task13 {
	public static void main(String[] args) {

        Staff doctor = new Doctor(5, 8);
        Staff nurse = new Nurse(6, 10);

        doctor.checkIn();
        System.out.println("Doctor:" + doctor.calculateDutyHours());
        doctor.checkOut();

        nurse.checkIn();
        System.out.println("Nurse: " + nurse.calculateDutyHours());
        nurse.checkOut();
    }

}
abstract class Staff {

    void checkIn() {
        System.out.println("checked in");
    }

    void checkOut() {
        System.out.println("checked out");
    }

    abstract int calculateDutyHours();
}

class Doctor extends Staff {

    private int daysWorked;
    private int hoursPerDay;

    Doctor(int daysWorked, int hoursPerDay) {
        this.daysWorked = daysWorked;
        this.hoursPerDay = hoursPerDay;
    }

    
    int calculateDutyHours() {
        return daysWorked * hoursPerDay;
    }
}

class Nurse extends Staff {

    private int daysWorked;
    private int hoursPerDay;

    Nurse(int daysWorked, int hoursPerDay) {
        this.daysWorked = daysWorked;
        this.hoursPerDay = hoursPerDay;
    }

   
    int calculateDutyHours() {
        return daysWorked * hoursPerDay;
    }
}

