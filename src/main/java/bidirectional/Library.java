package bidirectional;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Library {
	
	@Id
	private String lib_name;
	private String lib_loc;
	private long zipcode;
	
	@OneToMany
	List<Book> books=new ArrayList<Book>();

	public String getLib_name() {
		return lib_name;
	}

	public void setLib_name(String lib_name) {
		this.lib_name = lib_name;
	}

	public String getLib_loc() {
		return lib_loc;
	}

	public void setLib_loc(String lib_loc) {
		this.lib_loc = lib_loc;
	}

	public long getZipcode() {
		return zipcode;
	}

	public void setZipcode(long zipcode) {
		this.zipcode = zipcode;
	}

	public List<Book> getBooks() {
		return books;
	}

	public void setBooks(List<Book> books) {
		this.books = books;
	}
	
	

}
