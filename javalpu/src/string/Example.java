package string;
//string is immutable
public class Example {
	public static void main(String[] args) {
		String s1 = "hii";
		String s2 = "byee";
		String s3 = s1;
		System.out.println(s3 == s1); //true
		 s3 = "hello";
		System.out.println(s1 == s3); //false
	}

}
