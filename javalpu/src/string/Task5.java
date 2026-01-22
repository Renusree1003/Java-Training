package string;
//convert odd index char to lower case
public class Task5 {
	public static void main(String[] args) {
		OddLower l = new OddLower("CORe JAvA");
		l.toLower();
	}

}

class OddLower{
	String input;
	OddLower(String input){
		this.input=input;
	}
	public void toLower() {
		StringBuilder sb = new StringBuilder();
		for(int i=0; i < input.length(); i++) {
			char ch = input.charAt(i);
			if(i % 2 != 0 && ch >= 'A' && ch <= 'Z') {
				ch = (char)(ch + 32);
			}
			sb.append(ch);
		}
		System.out.println(sb.toString());
	}
}
