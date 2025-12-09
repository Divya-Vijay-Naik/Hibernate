package Unidirection;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;




@Entity
public class Department {
	@Id
	private int dept_no;
	private String dept_name;
	private String dept_loc;

	
	
	public int getDept_no() {
		return dept_no;
	}

	public void setDept_no(int dept_no) {
		this.dept_no = dept_no;
	}

	public String getDept_name() {
		return dept_name;
	}

	public void setDept_name(String dept_name) {
		this.dept_name = dept_name;
	}

	public String getDept_loc() {
		return dept_loc;
	}

	public void setDept_loc(String dept_loc) {
		this.dept_loc = dept_loc;
	}

	



}
