package in.abhayit.Controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class DemoController {

	@GetMapping("/date")
	public ModelAndView getTodayDate()
	{
		ModelAndView mav = new ModelAndView();
		
		  LocalDate now  = LocalDate.now();
		  
		  String msgtext ="Todays Date is : "+ now;
		  
		mav.addObject("msg",msgtext);
		mav.setViewName("index");
		
		return mav;
	}
}
