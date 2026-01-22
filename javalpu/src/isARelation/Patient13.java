package isARelation;

public class Patient13 extends Person13{
	int pid;
	String disease;
	Patient13(String name, int age, int pid, String disease){
		super(name, age);
		this.pid = pid;
		this.disease = disease;
	}
	void sPatient() {
		super.display();
		System.out.println(pid);
		System.out.println(disease);
	}
	public static void main(String[] args) {
		Patient13 p = new Patient13("renu", 20, 101, "fever");
		p.sPatient();
	}
}
