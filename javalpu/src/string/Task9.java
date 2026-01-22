package string;
//program to print first and last char of a string
public class Task9 {
	public static void main(String[] args) {
		CharString c = new CharString("core java");
		c.charString();
	}

}
class CharString{
	String input;
	CharString(String input){
		this.input = input;
	}
	public void charString() {
		char First = input.charAt(0);
		char last = input.charAt(input.length() - 1);
		
		System.out.println("first:" + First);
		System.out.println("last:" + last);
	}
}
