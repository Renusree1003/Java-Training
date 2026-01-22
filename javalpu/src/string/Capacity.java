package string;

public class Capacity {
	public static void main(String[] args) {
		StringBuffer s = new StringBuffer();
		System.out.println(s.capacity());
		
		StringBuffer s1 = new StringBuffer();
		s1.append("hiii");
		System.out.println(s1.capacity());
		
		StringBuffer s2 = new StringBuffer(3);
		s2.append("hello");
		System.out.println(s2.capacity());
		
		StringBuffer s3 = new StringBuffer("hellooo");
		System.out.println(s3.capacity());
		//length()--> finds the length
		System.out.println(s3.length());
		
		//insert---> insert the char at given index
		System.out.println(s1.insert(2, "e"));
		
		//reverse--> reverse the string
		System.out.println(s2.reverse());
		
		//charAt--> prints the char at given index
		System.out.println(s2.charAt(4));
		
		//indexOf--> prints the indexno of the given char
		System.out.println(s2.indexOf("hel"));
		System.out.println(s3.indexOf("o"));
		
		//lastIndexOf--> prints the last index of the given char
		StringBuffer s4 = new StringBuffer("renu sree");
		System.out.println(s4.lastIndexOf("e"));
		
		//delete--> delete the char between the start index and end index
		System.out.println(s4.delete(2, 4));
		
		//deleteCharAt  --> delete the char at given index
		System.out.println(s1.deleteCharAt(4));
		
		//replace--> replaces the string between two index with the given string
		StringBuffer s5 = new StringBuffer("hello all hii");
		System.out.println(s5.replace(2, 4, "abc"));
		
		//setCharAt--> sets the new char at the given index
		StringBuffer s6 = new StringBuffer("Javaaa");
		s6.setCharAt(4, 'e');
		System.out.println(s6);
		
		
	}

}
