package com.example.main.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyController 
{
	@GetMapping("/")
	public String index(Model model )
	{
		List<Integer> list=new ArrayList<>();
		list.add(28);list.add(12);list.add(22);list.add(18);list.add(19);list.add(17);list.add(60);list.add(10);
		model.addAttribute("ages", list);
		model.addAttribute("name", "Anisha Singh Rajput");
		model.addAttribute("age", 22);
		model.addAttribute("photo", "logo.jpg");
		return "index";
	}
}
