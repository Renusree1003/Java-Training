package inheritance;
//loading process w.r.t object  
public class Sub1 extends Super1{
	Sub1(){
		System.out.println("from child");
	}
	public static void main(String[] args) {
		Sub1 s = new Sub1();
	}

}
