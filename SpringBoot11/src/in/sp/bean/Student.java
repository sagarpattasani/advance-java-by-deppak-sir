package in.sp.bean;

public class Student {
	 private String name;
	private int rollno;
	 private Address address;
	
	public void setName(String name) {
		System.out.println("sttter method name");
		this.name = name;
	}
	
	public void setRollno(int rollno) {
		System.out.println("sttter method  roll no ");
		this.rollno = rollno;
	}

	public void setAddress(Address address) {
		System.out.println("sttter method of addres  ");
		this.address = address;
	}
	public void display() {
		
		System.out.println(" name " +name);

		System.out.println(" rollno " +rollno);

		System.out.println(" address " +address);
	}


}
