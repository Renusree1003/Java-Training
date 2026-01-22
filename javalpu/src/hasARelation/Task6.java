package hasARelation;

public class Task6 {
	static class Engine{
		private int hp;
		
		public void setHp(int hp) {
			this.hp = hp;
		}
		public int getHp() {
			return hp;
		}
		Engine(int hp){
			this.hp = hp;
		}
		Engine(){
			
		}
	}
	
	static class Car{
		Engine e = new Engine();
		public void addEngine(Engine e1) {
			if(e1 == null) {
				this.e = e;
			}
		}
		public Engine getEngine() {
			return e;
		}				
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car c = new Car();
		c.getEngine().setHp(140);
		System.out.println(c.getEngine().getHp());
	}

}
