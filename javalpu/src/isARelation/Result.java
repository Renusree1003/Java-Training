package isARelation;

public class Result extends Marks{
	Result(int rollno, String name, int m1, int m2, int m3){
		super(rollno, name, m1, m2, m3);
	}
	void resultf() {
		int total = m1+m2+m3;
		double percentage = total / 3;
		System.out.println(rollno);
		System.out.println(name);
		System.out.println(total);
		System.out.println(percentage);
		
	}
	public static void main(String[] args) {
		Result r = new Result(101, "renu", 30, 20, 50);
		r.resultf();
		
		
		
	}

}
