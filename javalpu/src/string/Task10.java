package string;
//count number of words in a string
public class Task10 {
	public static void main(String[] args) {
		CountWords n = new CountWords("she is my friend");
		n.countWords();
	}

}
class CountWords{
	String input;
	CountWords(String input){
		this.input = input;
	}
	
	public void countWords() {
		int count =1;
		for(int i =0; i < input.length();i++) {
			if(input.charAt(i) == ' ') {
				count++;
			}
		}
		System.out.println(count);
	}
}
