package hasARelation;

import has_a_relationship.Book;

public class Task7 {
	static class Book{
		private String title;
		public void setTitle(String title) {
			this.title = title;
		}
		public String getTitle() {
			return title;
		}
		Book(String title){
			this.title = title;
		}
		Book(){
			
		}
	}
	
	static class Library {
		Book[] book = new Book[3];
		int i = 0;
		void addBook(Book b) {
			if(i < book.length){
			book[i] = b;
			i++;
			} else {
				System.out.println("Invalid length");
			}
			
		}
		Book[] getBook() {
			return book;
		}

	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Library l = new Library();
		l.addBook(new Book("abcd"));
		l.addBook(new Book("abc1"));
		l.addBook(new Book("abc3"));
		for(int i = 0; i < l.getBook().length;i++) {
			System.out.println(l.getBook()[i].getTitle());
		}
		

	}

}
