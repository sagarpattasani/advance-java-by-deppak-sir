package in.sp.beans;

public class Student {
private String name;
private int rollno;
private String address;

public Student(String name, int rollno, String address) {
	super();
	this.name = name;
	this.rollno = rollno;
	this.address = address;
}

public void display()
{
	System.out.println("name" +name);
	System.out.println("name" +rollno);
System.out.println("name" +address);
}
}