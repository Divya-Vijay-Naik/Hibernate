package bidirectional;

import java.beans.PersistenceDelegate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Main {
public static void main(String[] args) {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("dev");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	Library library=new Library();
	library.setLib_name("National Library");
	library.setLib_loc("Delhi");
	library.setZipcode(123456);
	
	Book b1=new Book();
	b1.setAuthor("APJ Abdul Kalam");
	b1.setBook_id(9846);
	b1.setBook_name("Wings Of Fire");
	b1.setBook(b1);
	
	Book b2=new Book();
	b2.setAuthor("A. M. Grotticelli");
	b2.setBook_id(10946);
	b2.setBook_name("Can we be strangers Again?");
	b1.setBook(b2);
	
	List<Book> list=new ArrayList<Book>();
	list.add(b1);
	list.add(b2);
	
	library.setBooks(list);
	
	entityTransaction.begin();
	entityManager.persist(library);
	entityManager.persist(b1);
	entityManager.persist(b2);
	entityTransaction.commit();
	
}
}
