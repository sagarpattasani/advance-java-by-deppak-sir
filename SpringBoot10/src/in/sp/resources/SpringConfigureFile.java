package in.sp.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.bean.Address;
import in.sp.bean.Student;

@Configuration
public class SpringConfigureFile {

	@Bean
	public  Address createobjAdd() {
		Address ad= new Address(122, "cuttack",754009 );
		return ad;
		
		
		
	}
	@Bean
	public  Student createobbjStd() {
		Student st= new Student("sagar", 185, createobjAdd());
		return st;
		
}
}
