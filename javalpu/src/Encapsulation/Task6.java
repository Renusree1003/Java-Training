package Encapsulation;

public class Task6 {
	private int age;
	public void setAge(int age) {
		if(age > 5 && age < 25) {
			this.age = age;
		} else {
			System.out.println("Enter the age between 5 and 25");
		}
	}
	
	public int getAge() {
		return age;
	}
	public static void main(String[] args) {
		Task6 a = new Task6();
		a.setAge(19);
		System.out.println(a.getAge());
	}

}
