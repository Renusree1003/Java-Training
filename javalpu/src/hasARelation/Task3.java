package hasARelation;

public class Task3 {
	
	static class Ram{
		private int size;
		
		public void setSize(int size) {
			this.size = size;
		}
		
		public int getSize() {
			return size;
		}
	
	static class Cpu{
		private String pro;
		
		public void setPro(String pro) {
			this.pro = pro;
		}
		public String getPro() {
			return pro;
		}
	
		
		Ram r = new Ram();
		public Ram getRam() {
			return r;
		}
	}
		
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Cpu c = new Cpu();
		c.getRam().setSize(50);
		System.out.println(c.getRam().getSize());

	}
	}

}
