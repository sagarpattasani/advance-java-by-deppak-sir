package in.sp.bean;

public class Student {
	 private String name;
	private int rollno;
	 private Address address;
	
	
	public Student(String name, int rollno, Address address) {
		super();
		this.name = name;
		this.rollno = rollno;
		this.address = address;
	}


	public void display() {
		
		System.out.println(" name " +name);

		System.out.println(" rollno " +rollno);

		System.out.println(" address " +address);
	}

}
