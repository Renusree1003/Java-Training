package string;
//program to convert string to lowercase without using inbuilt method 
public class Task1 {
	public static void main(String[] args) {
		Lower obj = new Lower("HellO WorLd");
		obj.toLower();
	}

}

 class Lower{
	String input;
	Lower(String input){
		this.input = input;
		
	}
	public void toLower() {
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i < input.length(); i++) {
			char ch = input.charAt(i);
			
			if(ch >= 'A' && ch <= 'Z') {
				ch = (char) (ch+32);
			}
			sb.append(ch);
		}
		System.out.println(sb.toString());
	}
}
