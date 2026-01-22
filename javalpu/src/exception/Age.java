package exception;

public class Age {
	public static void main(String[] args) {
		try {
		checkAge(12);
		}catch(InvalidAgeException n){
			System.out.println(n.getMessage());
		}
		
	}
	public static void checkAge(int age) throws InvalidAgeException{
		if(age > 18) {
			System.out.println("eligible");
		} else {
			//throw object explicitily
			throw new InvalidAgeException("min age is 18");
		}
	}

}

class InvalidAgeException extends Throwable{
	InvalidAgeException(String msg){
		super(msg);
	}
}