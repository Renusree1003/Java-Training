package polymorphism1;

public class PermanentE extends Employee{
	int basic;
	int bonus;
	PermanentE(int basic, int bonus){
		this.basic = basic;
		this.bonus = bonus;
	}
	double salary() {
		return bonus+basic;
	}

}
