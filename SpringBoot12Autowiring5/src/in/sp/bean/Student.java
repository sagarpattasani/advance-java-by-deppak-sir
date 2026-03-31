package in.sp.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Student {
	 private String name;
	private int rollno;
	@Autowired
	@Qualifier("createobjAdd")
	 private Address address;
	//@Autowired
	
	private Subject subject;
	


	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public void setName(String name) {
		System.out.println("sttter method name");
		this.name = name;
	}
	
	public void setRollno(int rollno) {
		System.out.println("sttter method  roll no ");
		this.rollno = rollno;
	}

	
	public Subject getSubject() {
		return subject;
	}

	public void setSubject(Subject subject) {
		this.subject = subject;
	}

	public void display() {
		
		System.out.println(" name " +name);

		System.out.println(" rollno " +rollno);

		System.out.println(" address " +address);
		System.out.println("suject" + subject);
	}


}
