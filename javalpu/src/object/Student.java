package object;

public class Student {
	int id;
	String name;
	Student(int id, String name){
		this.id = id;
		this.name = name;
	}
	
	//override the toString();
	public String toString() {
		
		return "id:" + id + "," +"name:"+ name;
	}
	public boolean equals(Object O) {  // to compare the proporties in both objects...by default object is upcasting
		Student s = (Student)O;   ///so downcast this  
		return this.id == s.id && this.name == s.name;
	}
	
	//override hash code method
	public int hashCode() {
		return id + name.hashCode();
	}

}
