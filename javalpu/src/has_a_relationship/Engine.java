package has_a_relationship;

public class Engine {
	private int hp;
	private String fuel;

	public int getHp() {
		return hp;
	}

	public void setHp(int hp) {
		this.hp = hp;
	}
	
	public String getFuel() {
		return fuel;
	}

	public void setFuel(String fuel) {
		this.fuel = fuel;
	}

	Engine(String fuel){
		this.fuel = fuel;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
