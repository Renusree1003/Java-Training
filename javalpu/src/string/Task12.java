package string;
//programm to remove vowel from a string
public class Task12 {
	public static void main(String[] args) {
		RemoveVowel r = new RemoveVowel("core java");
		r.removeVowel();
	}

}
class RemoveVowel{
	String input;
	RemoveVowel(String input){
		this.input = input;
	}
	public void removeVowel() {
		StringBuilder sb = new StringBuilder();
		for(int i =0; i < input.length(); i++) {
			char ch = input.charAt(i);
			if(!(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' || ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')) {
				sb.append(ch);
			}
		}
		System.out.println(sb.toString());
	}
}
