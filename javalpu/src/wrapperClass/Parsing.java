package wrapperClass;

public class Parsing {
	public static void main(String[] args) {
		//converting string to number format
		String s = "123";
		int a = Integer.parseInt(s);
		System.out.println(a);
		
		String s1 = "678";
		double d = Double.parseDouble(s1);
		System.out.println(d);
		
		//converting string to wrapper type
		String s2 = "345";
		Integer i2 = Integer.valueOf(s2);
		System.out.println(i2);
		
		
		//unparsing-->primitive type to string
		int a2 = 90;
		String s3 = String.valueOf(a2);
		System.out.println(a2);
		System.out.println(s3+"hii");
		
		
		//convert wrapper type to string
		Integer I1 = 203;
		String s4 = Integer.toString(I1);
		System.out.println(s4);
	}

}
