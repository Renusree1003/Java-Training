package object;


public class Compare {
	
	
	public static void main(String[] args) {
		String s1 = "aat";
		String s2 = "Cant";
		System.out.println(s1.compareTo(s2));
		System.out.println(s1.compareToIgnoreCase(s2));
		
		char[] arr = {'a','b','c','f'};
		String s = new String(arr);
		System.out.println(s);
	}

}
