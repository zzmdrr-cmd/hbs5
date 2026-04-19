package com.yjb.business.app.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.yjb.business.app.form.RequestLoginDto;
import com.yjb.business.app.form.RequestRegistDto;
import com.yjb.business.app.service.LoginService;
//@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/login")
public class LoginController {

	@Autowired
	LoginService loginService;

	@GetMapping("/getUserByPwd")
	public String getUserByPwd( RequestLoginDto login) {
		return loginService.getUserByPwd(login);
	}

	@PostMapping("/regist")
	public String insertUser(RequestRegistDto RequestRegistDto) {
		return loginService.insertUser(RequestRegistDto);
	}
}
