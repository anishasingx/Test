package com.example.demo.Controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.GetExchange;

@Controller
public class MyController
{
	@GetMapping("/hello")
	public String sayHello()
	{
		return "redirect:/hello.html";
	}
	@GetMapping("/contact")
	public String showContact()
	{
		return "redirect:/contact.html";
	}
	@GetMapping("/about")
	public String showAbout()
	{
		return "redirect:/about.html";
	}
}
