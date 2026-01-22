package string;
//program to convert char at even index to upper case
public class Task4 {
	public static void main(String[] args) {
		Evenindex e = new Evenindex("core java");
		e.toUpper();
	}

}
class Evenindex{
	String input;
	Evenindex(String input){
		this.input = input;
	}
	public void toUpper() {
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i < input.length(); i++) {
			char ch = input.charAt(i);
			
			if(i % 2 == 0 && ch >= 'a' && ch <= 'z') {
				ch = (char)(ch-32);
			}
			sb.append(ch);
		}
		System.out.println(sb.toString());
		
	}
}
