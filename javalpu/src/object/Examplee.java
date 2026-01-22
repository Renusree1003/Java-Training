package object;

public class Examplee {
	
	public static void main(String[] args) {
		String s = "hii";
		String s1 = new String("hii");
		String s2 = "byee";
		System.out.println(s == s1);  //compares reference
		System.out.println(s == s2);
		System.out.println(s.equals(s2));
		System.out.println(s.equals(s1)); //compares content
		 
	}

}
