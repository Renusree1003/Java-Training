package string;
//program to remove space from given string using built in method
public class Task8 {
	public static void main(String[] args) {
		RemoveSpace r = new RemoveSpace("Core java");
		r.removeSpace();
	}

}
class RemoveSpace{
	String input;
	RemoveSpace(String input){
	this.input = input;
	}
	public void removeSpace() {
		String result = input.replace(" ", "");
		System.out.println(result);
	}
}