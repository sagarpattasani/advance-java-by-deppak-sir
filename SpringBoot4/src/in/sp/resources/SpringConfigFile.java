package in.sp.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.beans.Student;


@Configuration// xml file we copy paste the code same as the we this annotation use (looking the xml file of the springBoot3 project)

public class SpringConfigFile {
	
	@Bean ("StdObj") // we write in xml file <Bean>  same here we do with  the annotation
	
	public Student  createStudentBeanObject() {
		Student std= new Student();
		std.setName("sagar");
		std.setRollno(103);
		std.setEmail("sagarpattasani185@gmail.com");
		return std;
		
	}


	@Bean ("StdObj2") 
	
	public Student  createStudentBeanObject2() {
		Student std= new Student();
		std.setName("alok");
		std.setRollno(104);
		std.setEmail("alok185@gmail.com");
		return std;
		
	}

}
