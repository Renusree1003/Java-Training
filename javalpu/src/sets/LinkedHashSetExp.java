//sort the hashset by name
package sets;
import java.util.*;
public class LinkedHashSetExp {
public static void main(String[] args) {
	HashSet<Teacher> h = new HashSet<>();
	h.add(new Teacher(101, "kavya"));
	h.add(new Teacher(102, "renu"));
	h.add(new Teacher(103, "dinga"));
	
	ArrayList<Teacher> l = new ArrayList<>(h);
	Collections.sort(l, new SortByName());
	for(Teacher t : l) {  
	System.out.println(t);
	}
}
}

class Teacher{ 
	int id;
	String name;
	Teacher(int id, String name){
		this.id = id;
		this.name = name;
	}
	public String toString() {
		return id + " " + name;
	}
}

class SortByName implements Comparator<Teacher>{
	public int compare(Teacher t1, Teacher t2) {
		return t1.name.compareTo(t2.name);
	}
}