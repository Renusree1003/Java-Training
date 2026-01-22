package Encapsulation;

public class Task5 {
	private int availBooks;
	public void setBooks(int availBooks) {
		if(availBooks > 0) {
			this.availBooks = availBooks;
		}
	}
	public int getBooks() {
		return availBooks;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Task5 b = new Task5();
		b.setBooks(20);
		System.out.println(b.getBooks());

	}

}
