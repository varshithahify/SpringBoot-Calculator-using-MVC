package com.m4.SpringBoot_CalculatorMVC;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
@Controller
public class CalciController {
	
	
	@RequestMapping("/")
	public String loadCalci() {
		return "calci.html";
	}
	@RequestMapping("/add")
	@ResponseBody
	public String add(@RequestParam int num1, @RequestParam int num2) {
	return "the sum is"+ (num1+num2);
	}
	@RequestMapping("/sub")
	@ResponseBody
	public String sub(@RequestParam int num1, @RequestParam int num2) {
	return "the difference is"+ (num1-num2);
	}
	@RequestMapping("/mul")
	@ResponseBody
	public String mul(@RequestParam int num1, @RequestParam int num2) {
	return "the product is"+ (num1*num2);
	}
	@RequestMapping("/div")
	@ResponseBody
	public String div(@RequestParam int num1, @RequestParam int num2) {
	return "the quotient is"+ (num1/num2);
	}
 
}

