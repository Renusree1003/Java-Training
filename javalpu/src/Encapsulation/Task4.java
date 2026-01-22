package Encapsulation;

public class Task4 {
	private int volume;
	public void setVolume(int volume) {
		if(volume > 0 && volume < 100) {
			this.volume = volume;
		} else {
			System.out.println("set the volume between 0 and 100");
		}
	}
	public int getVolume() {
		return volume;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Task4 v = new Task4();
		v.setVolume(10);
		System.out.println(v.getVolume());

	}

}
