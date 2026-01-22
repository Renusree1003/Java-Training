package arrayList;
import java.util.*;
import java.util.Scanner;
public class Example5 {
	public static void main(String[] args) {
		ArrayList<Student1> a = new ArrayList<>();
		a.add(new Student1(101, "renu"));
		a.add(new Student1(101, "neha"));
		a.add(new Student1(103, "dinga"));
		//System.out.println(a);
		
		Scanner sc = new Scanner(System.in);
		int sid = sc.nextInt();
		boolean found = false;
		ListIterator i = a.listIterator();
		while(i.hasNext()) {
			Student1 s = (Student1)i.next(); 
			if(s.id == sid) {
				System.out.println("student exists: " + s.name);
				found = true;
				//break;
			}
		}if(!found) {
				System.out.println("student not exists");
			
		}
		
//		int sid = 102;
//			for(Student1 s : a) {
//			if(s.id == sid) {
//				System.out.println("student exists: " + s.name);
//				break;
//			}else {
//				System.out.println("student not exists");
//			} 
//		}
//		
//		ArrayList a1 = new ArrayList();
//		a1.add(10);
//		a1.add("haii"); 
//		a1.add(20);
//		a1.add("byee");
//		a1.add(10);
//		System.out.println(a1);
//		System.out.println(a1.contains(20));    //checks if the element is present
//		System.out.println(a1.indexOf(10));     //returns the index of the element
//		System.out.println(a1.lastIndexOf(10));  //returns the last index of the element
//		System.out.println(a1.get(3));           //returns the element in the index
	}
}

class Student1{
	int id;
	String name;
	Student1(int id, String name){
		this.id = id;
		this.name = name;
	}
	public String toString() {
		return id + "," + name;
	}
}
