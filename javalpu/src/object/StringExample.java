package object;

public class StringExample {
	public static void main(String[] args) {
		//concat  ---> combines the both strings
		String s1 = "renu";
		String s2 = "sree";
		String s3 = " renu sree";
		System.out.println(s1.concat(s2));
		
		//length ---> finds the length of the string
		System.out.println(s1.length());
		System.out.println(s2.length());
		
		//charAt ---> finds the char at the index
		System.out.println(s1.charAt(3));
		System.out.println(s2.charAt(2));
		
		//compareTo ---> compares the content and return +ve value if string 1 greater, and -ve value if string 2 is greater and 0 if both are equal
		System.out.println(s1.compareTo(s2));
		
		//equals ---> compares the content
		System.out.println(s1.equals(s2));
		
		//startsWith  ---> checks if it starts with specified prefix
		System.out.println(s1.startsWith(s2));
		
		//endsWith  ---> tests if the string ends with specified suffix
		System.out.println(s1.endsWith(s2));
		
		//toUpperCase  ---> converts to upper case
		System.out.println(s1.toUpperCase());
		System.out.println(s2.toUpperCase());
		
		//toLowerCase ---> converts to lower case
		System.out.println(s1.toLowerCase());
		System.out.println(s2.toLowerCase());
		
		//trim ---> removes spaces at first and last
		System.out.println(s1.trim());
		System.out.println(s3.trim());
		
		//split ---> slits the string into array of strings
		String s4 = "Welcome to lpu to class";
		String[] s = s4.split("to");
		System.out.println(s[2]);
		
		
		//replace --->replaces the old char to new char
		System.out.println(s1.replace("r", "a"));
		
		
	}

}
