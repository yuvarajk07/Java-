package Oops1;

public class Composition2 {
	public static void main(String[] args) {
		Book b=new Book();
		b.bookId=345;
		b.title="Java basics";
		b.author="Murali";
		b.publisher="Person";
		b.price=1000;
		
		Library l=new Library();
		l.libraryId=84857859;
		l.libraryName="Anna Library";
		l.location="Chennai";
		l.book=b;
		
		System.out.println("Library Id : "+l.libraryId+" Library Name: "+l.libraryName+" Library Location : "+l.location);
		System.out.println("Book Id : "+l.book.bookId+" Book Title : "+l.book.title+" Book Author : "+l.book.author+" Book Publisher : "+l.book.publisher+" Book Price : "+l.book.price);
		
	}

}
class Library {
	
	 int libraryId;
	 String libraryName;
	 String location;
	 Book book;
	
}

class Book {
	 int bookId;
	 String title;
	 String author;
	 String publisher;
	 double price;
	
	
}
