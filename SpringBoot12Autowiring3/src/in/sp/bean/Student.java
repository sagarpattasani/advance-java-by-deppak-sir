package in.sp.bean;

import org.springframework.beans.factory.annotation.Autowired;

public class Student {
	 private String name;
	private int rollno;
	@Autowired
	 private Address address;
	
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

	
	public void display() {
		
		System.out.println(" name " +name);

		System.out.println(" rollno " +rollno);

		System.out.println(" address " +address);
	}


}
