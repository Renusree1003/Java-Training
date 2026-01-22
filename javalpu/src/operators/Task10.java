package operators;

public class Task10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String user = "renu";
		String pass = "abcd";
		boolean lock = false;
		int count = 1;
		
		String login = (user != "renu" || pass != "abcd" ? "Login failed" : "Login success");
		int d = (user != "renu" || pass != "abcd" && lock == false) ? count+= 1 : count;
		String s = (user != "renu" || pass != "abcd") ? "count locked" : "count increased";
		
		
		System.out.println(login);
		System.out.println(d);
		System.out.println(s);

	}

}
