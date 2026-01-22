package exception;

public class Task10 {
	public static void main(String[] args) {
		try {
			App.login("renu", 1234, false, false);
		} catch(WrongCredentialsException | ServerDownException | TokenExpiredException e) {
			System.out.println(e.getMessage());
		}
	}

}

class App{
	static String username = "renu";
	static int password = 1234;
	
	public static void login(String username, int password, boolean server, boolean token) throws WrongCredentialsException, ServerDownException, TokenExpiredException{
		if(username != "renu" && password != 1234) {
			throw new WrongCredentialsException("invalid credentials");
		} else {
			System.out.println("valid credentials");
		} if(!server) {
			throw new ServerDownException("Server down");
		} else {
			System.out.println("server connected");
		} if(!token) {
			throw new TokenExpiredException("Token expired");
		} else {
			System.out.println("successful token");
		}
	}
}
class WrongCredentialsException extends Exception{
	WrongCredentialsException(String msg){
		super(msg);
	}
}

class ServerDownException extends Exception{
	ServerDownException(String msg){
		super(msg);
	}
}

class TokenExpiredException extends Exception{
	TokenExpiredException(String msg){
		super(msg);
	}
}
