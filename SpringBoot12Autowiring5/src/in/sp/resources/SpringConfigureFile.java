package in.sp.resources;
import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.bean.Address;
import in.sp.bean.Student;
import in.sp.bean.Subject;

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
	public  Address createobjAdd2() {
		Address ad= new Address();
		ad.setCity("nateri");
		ad.setHouseno(4512);
		ad.setPincode(754008);
		
		return ad;
		
		
	}
	public Subject createobjsub() {
		Subject sb= new Subject();
		List<String> subjectList= new ArrayList<String>();
		subjectList.add("java");
		subjectList.add("python");
		subjectList.add("c");
		sb.setSujects(subjectList);
		return sb;
		
	
	}
	@Bean
	public  Student createobbjStd() {
		Student st= new Student() ;
	
		st.setName("alok");
		st.setRollno(185);
		//st.setAddress(createobjAdd());
		//st.setSubject(createobjsub());
		
		
		return st;
		
}
}
