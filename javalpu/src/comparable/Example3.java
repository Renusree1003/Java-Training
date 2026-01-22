package comparable;
import java.util.*;
////------------------COMPARATOR----------------
public class Example3 {
	public static void main(String[] args) {
		ArrayList<Trainer> a = new ArrayList<>();
		a.add(new Trainer(109, "renu", "java"));
		a.add(new Trainer(120, "kavya", "sql"));
		a.add(new Trainer(120, "harika", "python"));
		a.add(new Trainer(117, "shradhha", "c++"));
		
//		System.out.println("--before sorting---");
//		for(Trainer t : a) {
//			System.out.println(t);
//		}
//		System.out.println("---After sorting with id---");
//		Collections.sort(a, new SortById()); 
//		for(Trainer t : a) {
//			System.out.println(t);
//		}
//		System.out.println("---After sorting with name---");
//		Collections.sort(a, new SortByName());
//		for(Trainer t : a) {
//			System.out.println(t);
//		}
		Collections.sort(a, new SortBy());
		for(Trainer t : a) {
			System.out.println(t);
		}
		
	}

}

class Trainer{
	int id;
	String name;
	String sub;
	Trainer(int id, String name, String sub){
		this.id = id;
		this.name = name;
		this.sub = sub;
	}
	public String toString() {
		return id + " " + name + " " + sub;
	}
}

class SortById implements Comparator<Trainer>{
	public int compare(Trainer t1, Trainer t2) {
		return t1.id - t2.id;
	}
}

class SortByName implements Comparator<Trainer>{
	public int compare(Trainer t1, Trainer t2) {
		return t1.name.compareTo(t2.name);
	}
}

///compare by id, if ids are same then compare by name
class SortBy implements Comparator<Trainer>{
	public int compare(Trainer t1, Trainer t2) {
		int idCompare = t1.id - t2.id;
		if(idCompare == 0) {
			return t1.name.compareTo(t2.name);
		}
		return idCompare;
	}
}
