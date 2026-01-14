package com.example.SpringBootDemo1;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FirstController {
	
	@RequestMapping("abcd")
	public String  printSuccess()
	{
		return "Success";
	}
	
	@RequestMapping("xyz")
	public String  printWelcome()
	{
		return "Welcome!";
	}
	

}
