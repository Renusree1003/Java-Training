package string;
//count number of vowels, consonants, special characters in the string
public class Task2 {
	public static void main(String[] args) {
		Count c = new Count("Renu908@");
		c.toCount();
	}

}
class Count{
	String input;
	Count(String input){
		this.input = input;
	}
	public void toCount() {
		int vowels = 0, consonants = 0, digits = 0, specialChar = 0;
		for(int i=0; i < input.length(); i++) {
			char ch = input.charAt(i);
			
			if(ch >= '0' && ch <= '9') {
				digits++;
			} else if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
				if(ch == 'A' ||ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' || ch == 'a' ||ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
					vowels++;
				} else {
					consonants++;
				}
			}
			else {
				specialChar++;
			}
		}
		System.out.println("Vowels: " + vowels);
		System.out.println("consonants: " + consonants);
		System.out.println("digits: " + digits);
		System.out.println("special char:" + specialChar);
	}
}