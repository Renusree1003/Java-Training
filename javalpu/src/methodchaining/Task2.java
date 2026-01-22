package methodchaining;

public class Task2 {
	private String name;
	private int age;
	private int clas;

	public String getName() {
		return name;
	}

	public Task2 setName(String name) {
		this.name = name;
		return this;
	}

	public int getAge() {
		return age;
	}

	public Task2 setAge(int age) {
		this.age = age;
		return this;
	}

	public int getClas() {
		return clas;
	}

	public Task2 setClas(int clas) {
		this.clas = clas;
		return this;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(new Task2().setName("renu").setAge(20).setClas(10));

	}
	public String toString() {
		return "name: " + name + "age: " + age + "class: " + clas;
	}

}
