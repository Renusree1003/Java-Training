package Encapsulation;

public class Task9 {
	private String password;
	public void setPass(String password) {
		if(password != null && password.length() > 8) {
			this.password = password;
		} else {
			System.out.println("Invalid password");
		}
	}
	
	public String getPass() {
		return password;
	}
	public static void main(String[] args) {
		Task9 p = new Task9();
		p.setPass("passwordabc");
		System.out.println(p.getPass());
		
	}

}
