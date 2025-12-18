package com.exmple.test.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	@GetMapping("/view/home/main")
	public String showMain() {

		return "home/main";
	}

	@GetMapping("/")
	public String showRoot() {
		return "redirect:/view/home/main";
	}
}