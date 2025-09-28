package com.soademo.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.soademo.models.User;
import com.soademo.utils.JwtUtil;

@RestController
@RequestMapping(value = "/auth")
public class AuthController {
	
	
	@PostMapping(value = "/login")
	@ResponseBody
	public String login(@RequestBody  User user) {
		String userName = user.getUserName();
		String passWord = user.getPassWord();
		
		
        if ("admin".equals(userName) && "123".equals(passWord)) {
            String token = JwtUtil.generateToken(userName);
            return "Bearer " + token;
        }
        return "Invalid username or password!";
	}
	
}
