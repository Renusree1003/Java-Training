package interface1;

public class DriverC {
	public static void main(String[] args) {
		Wagonr w = new Wagonr();
		w.setSedan(false);
		w.setSeats(5);
		System.out.println(w.getMileage(60));
		
		
		HondaCity h = new HondaCity();
		h.setSedan(true);
		h.setSeats(8);
		System.out.println(w.getMileage(80));
		
		InnovaCrysta i = new InnovaCrysta();
		i.setSeats(7);
		i.setSedan(true);
		System.out.println(i.getMileage(90));
	}

}
