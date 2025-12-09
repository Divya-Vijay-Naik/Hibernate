package bidirectional;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Book {
	@Id
private int book_id;
private String book_name;
private String author;

@ManyToOne
Book book;

public int getBook_id() {
	return book_id;
}

public void setBook_id(int book_id) {
	this.book_id = book_id;
}

public String getBook_name() {
	return book_name;
}

public void setBook_name(String book_name) {
	this.book_name = book_name;
}

public String getAuthor() {
	return author;
}

public void setAuthor(String author) {
	this.author = author;
}

public Book getBook() {
	return book;
}

public void setBook(Book book) {
	this.book = book;
}

@Override
public String toString() {
	return "Book [book_id=" + book_id + ", book_name=" + book_name + ", author=" + author + ", book=" + book + "]";
}

}
