package in.sp.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.bean.Address;
import in.sp.bean.Student;

@Configuration
public class SpringConfigFile {
	
	
	
	@Bean
	public Address createobj() {
		Address addr=  new Address();
		addr.setCity("bbsr");
		addr.setHouseno(123);
		addr.setPincode(754009);;
		return addr;
		
	}
	
	@Bean
	public Student createstobj() {
		Student st = new Student();
		st.setAddress(createobj());
		st.setName("alok");
		st.setRollno(185);
		return st;
		
		
		
	}
	
	

}
