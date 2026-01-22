package hasARelation;

public class Task2 {
	static class Book{
		private String title;
		
		public void setTitle(String title) {
			this.title = title;
		}
		
		public String getTitle() {
			return title;
		}
		public  Book(String title) {
			this.title = title;
		}
		public Book() {
			
		}
	}
	
	static class Library{
		Book[] b = {new Book("Book1"), new Book("Book 2"), new Book("Book 3")};
		
		public Book[] getBooks() {
			return b;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Library l = new Library();
		System.out.println(l.getBooks()[1].getTitle());
		

	}

}
