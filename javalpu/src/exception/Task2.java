package exception;

public class Task2 {
	public static void main(String[] args) {
		try {
			checkTemp(103 );
		}
		catch(TemperatureOutOfRangeException e){
			System.out.println(e.getMessage());
		}
		
	}
	public static void checkTemp(double temp) throws TemperatureOutOfRangeException{
		if(temp > -50 && temp < 100) {
			System.out.println("temperature is good");
		} else {
			throw new TemperatureOutOfRangeException("Temperature is out of range");
		}
	}

}

class TemperatureOutOfRangeException extends Exception{
	TemperatureOutOfRangeException(String msg){
		super(msg);
	}
}
