package in.sp.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Student {
	 private String name;
	private int rollno;
	@Autowired
	 private Address address;
	@Autowired
	@Qualifier("")
	private Subjects subject;
	
	public void setName(String name) {
		System.out.println("sttter method name");
		this.name = name;
	}
	
	public Subjects getSubject() {
		return subject;
	}

	public void setSubject(Subjects subject) {
		this.subject = subject;
	}

	public void setRollno(int rollno) {
		System.out.println("sttter method  roll no ");
		this.rollno = rollno;
	}

	
	public void display() {
		
		System.out.println(" name " +name);

		System.out.println(" rollno " +rollno);

		System.out.println(" address " +address);
		System.out.println( " subject " +subject);
	}


}
