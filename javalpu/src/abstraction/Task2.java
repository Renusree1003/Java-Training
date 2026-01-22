package abstraction;

public class Task2 {
	public static void main(String[] args) {
		Printable i = new InkjetPrinter();
		Printable l = new LaserPrinter();
		i.print();
		System.out.println(i.getPrintStatus());
		l.print();
		System.out.println(l.getPrintStatus());
	}

}
interface Printable {
	void print();
	String getPrintStatus();
}
class InkjetPrinter implements Printable{
	public void print() {
		System.out.println("Inkjet printer");
	}
	public String getPrintStatus() {
		return "printing....";
	}
}

class LaserPrinter implements Printable{
	public void print() {
		System.out.println("laser printer");
	}
	public String getPrintStatus() {
		return "printed..";
	}
}
