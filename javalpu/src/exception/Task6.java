package exception;

public class Task6 {
	public static void main(String[] args) {
		try {
			Exam.submitExam();
		} catch(InternetDisconnectException | SessionTimeoutException | FileUploadException e) {
			System.out.println(e.getMessage());
		}
	}

}

class Exam{
	static boolean internetConnection = true;
	static boolean sessionTimeout = true;
	static boolean fileUpload = true;
	
	public static void submitExam() throws InternetDisconnectException, SessionTimeoutException, FileUploadException{
		if(!internetConnection) {
			throw new InternetDisconnectException("Internet disconnected");
		} else {
			System.out.println("internet connected successfully");
		}if(!sessionTimeout) {
			throw new SessionTimeoutException("session exired");
		} else {
			System.out.println("session loggedin");
		} if(!fileUpload) {
			throw new FileUploadException("File not uploaded");
		} else {
			System.out.println("file uploaded");
		}
	}
}
class InternetDisconnectException extends Exception{
	InternetDisconnectException(String msg){
		super(msg);
	}
}

class SessionTimeoutException extends Exception{
	SessionTimeoutException(String msg){
		super(msg);
	}
}

class FileUploadException extends Exception{
	FileUploadException(String msg){
		super(msg);
	}
}