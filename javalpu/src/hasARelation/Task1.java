package hasARelation;

public class Task1 {
	static class Engine{
		private int hp;
		
		public void setHp(int hp) {
			this.hp=hp;
		}
		
		public int getHp() {
			return hp;
		}
	}
	
	static class Car{
		private String brand;
		
		public void setBrand(String brand) {
			this.brand = brand;
		}
		public String getBrand() {
			return brand;
		}
		Engine e = new Engine();
		
		public Engine getEngine() {
			return e;
		}
	}
	
	public static void main(String[] args) {
		Car c = new Car();
		c.getEngine().setHp(200);
		c.setBrand("KIA");
		System.out.println(c.getEngine().getHp());
		System.out.println(c.getBrand());
	}

}
