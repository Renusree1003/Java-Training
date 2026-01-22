package has_a_relationship;

public class Library {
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
