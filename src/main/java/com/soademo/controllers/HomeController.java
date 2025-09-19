package com.soademo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
	@GetMapping(value="/hi")
	public String sayHello() {
		return "Hello api";
	}
}
