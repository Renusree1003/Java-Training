package exception;

public class Task7 {
	public static void main(String[] args) {
		try {
			Doctor.patientRecords(123, false);
		} catch(PatientIdException | DatabaseConnectionException e) {
			System.out.println(e.getMessage());
		}
	}

}

class Doctor{
	public static void patientRecords(int id, boolean records) throws PatientIdException, DatabaseConnectionException{
		if(id == 0) {
			throw new PatientIdException("Patient does not exist");
		} else {
			System.out.println("patient exists");
		} if(!records) {
			throw new DatabaseConnectionException("database connection fails");
		} else {
			System.out.println("database connected");
		}
	}
}
class PatientIdException extends Exception{
	PatientIdException(String msg){
		super(msg);
	}
}

class DatabaseConnectionException extends Exception{
	DatabaseConnectionException(String msg){
		super(msg);
	}
}