package Encapsulation;

public class Task7 {
	private int eid;
	public void setId(int eid) {
		this.eid = eid;
	}
	public int getId() {
		return eid;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Task7 n = new Task7();
		n.setId(02);
		System.out.println(n.getId());

		
	}
}
