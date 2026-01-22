package string;
//program to count the number of spaces in a given string
public class Task3 {
	public static void main(String[] args) {
		Space s = new Space("Core Jave Training");
		s.countSpace();
	}

}

class Space{
	String input;
	Space(String input){
		this.input = input;
	}
	public void countSpace() {
		int count = 0;
		for(int i=0; i < input.length(); i++) {
			char ch = input.charAt(i);
			if(ch == ' ') {
				count++;
			}
		}
		System.out.println(count);
	}
}
