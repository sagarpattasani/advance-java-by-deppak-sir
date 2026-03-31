package in.sp.main;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller

public class MyController {
	
	//@RequestMapping(value="/hellopage" ,method=RequestMethod.GET);
	@GetMapping("/hellopage")
	public ModelAndView openHelloPage() {
		System.out.println("openhellopage() method executed ");
		ModelAndView mav = new ModelAndView();
		mav.setViewName("hello");
		return mav;
	}
	@GetMapping
	public String openAboutUsPage() {
		return "about-us";
	}
	@GetMapping
	public String openFormPage() {
		return "my-form";
	}

}
