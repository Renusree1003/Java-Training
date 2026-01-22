package object;

public class Driver {
	public static void main(String[] args) {
		Student s1 = new Student(101, "renu");
		Student s2 = new Student(101, "renu");
		//System.out.println(s1);
		//System.out.println(s.name);
		System.out.println(s1.toString());
		System.out.println(s1.equals(s2)); 
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(s1.hashCode() == s2.hashCode());
		System.out.println(s1.getClass());//give full class name & package name along with component
		System.out.println(s2.getClass().getName()); //give only class name and package name
		System.out.println(s1.getClass().getSimpleName()); //gives only class name
		System.out.println(s1.getClass().getModifiers());//gives no of modifiers
		System.out.println(s1.getClass().getPackageName());//gives package name
		
	}

}
