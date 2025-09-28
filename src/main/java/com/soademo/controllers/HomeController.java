package com.soademo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletRequest;
import com.soademo.models.UserDetail;

@RestController
@RequestMapping(value = "/api/home")
public class HomeController {
	@GetMapping(value="/hi")
	public String sayHello(HttpServletRequest request) {
		UserDetail userDetail = (UserDetail) request.getAttribute("userDetail");
		if (userDetail != null) {
			return "Hello, " + userDetail.getUsername() + "! Your token: " + userDetail.getToken();
		} else {
			return "Hello api (no user info)";
		}
	}
}
