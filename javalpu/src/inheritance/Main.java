package inheritance;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//w.r.t parent classname
		Super.demo(); //parent static
		//Super.test(); //parent non static
		//Super.demo1(); //child static
		//Super.test1(); //child non-static
		System.out.println("*********");
		
		//w.r.t child class name
		Sub.demo(); //parent static
		//Sub.test(); //parent non static
		Sub.demo1(); //child static
		//Sub.test1(); //child non static
		
		System.out.println("*********");
		//w.r.t parent object
		Super s = new Super();
		s.demo();  //parent static
		s.test();   //parent non static
		//  s.demo1();   //child static
		//s.test1();   //child non static
		
		System.out.println("*********");
		Sub s1 = new Sub();
		s1.demo();   //parent static
		s1.test();   //parent non static
		s1.demo1();   //child static
		s1.test1();  //child non static

	}

}
