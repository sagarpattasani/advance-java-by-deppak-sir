package in.sp.resources;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.bean.Address;
import in.sp.bean.Student;

@Configuration
public class SpringConfigureFile {

	@Bean
	public  Address createobjAdd() {
		Address ad= new Address();
		ad.setCity("bbsr");
		ad.setHouseno(1234);
		ad.setPincode(754009);
		
		return ad;
		
		
	}
	@Bean
	public  Student createobbjStd() {
		Student st= new Student() ;
	
		st.setName("alok");
		st.setRollno(185);
		//st.setAddress(createobjAdd());
		return st;
		
}
}
