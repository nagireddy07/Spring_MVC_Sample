package com.demo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {
	
	@RequestMapping("/")
	public String home() {
		return "index";
	}
	
	@RequestMapping("add")
	public ModelAndView add(@RequestParam("num1") int num,int num2,ModelAndView mv) { //@RequestParam("num2")
		int result = num+num2;
		mv.addObject("result", result);
		mv.setViewName("result");
		return mv;
	}
	
	@RequestMapping("student")
	public String student(Student student) {  //@ModelAttribute("student")
		
		return "studentObj";
	}
	
	@ModelAttribute("course")
	public String courseName() {
		return "JAVA";
	}
}
