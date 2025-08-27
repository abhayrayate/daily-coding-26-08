package in.abhayit.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class WelcomeController {

	@GetMapping("/welcome")//ek controller zla tyala /welcome url pattern ahe 
	public ModelAndView getWelcomeMsg()
	{
		ModelAndView mav = new ModelAndView();
		
		mav.addObject("msg","Welcome To Spring MVC Started");
		mav.setViewName("index");
		
		return mav;
	}
	
	@GetMapping("/evening")
	public ModelAndView getGreetMsg()
	{
		ModelAndView mav = new ModelAndView();
		
		mav.addObject("msg","Good Evening---??");
		mav.setViewName("index");
		
		return mav;
	}
	
}
