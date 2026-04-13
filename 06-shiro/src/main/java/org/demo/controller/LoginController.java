package org.demo.controller;

import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.subject.Subject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;

/**
 *
 */
@Controller
public class LoginController {


	@PostMapping("/sublogin")
	public String sublogin(String username ,String password
			, @RequestParam(defaultValue = "false") boolean rememberMe,
						   HttpSession session) {
		Subject subject = SecurityUtils.getSubject();
		UsernamePasswordToken token = new UsernamePasswordToken(username, password,rememberMe);
		try {
			subject.login(token);
		} catch (Exception e) {
			e.printStackTrace();
			return "login";
		}
		return "index";
	}

//	@PostMapping("/logout")
//	public String logout() {
//		Subject subject = SecurityUtils.getSubject();
//		UsernamePasswordToken token = new UsernamePasswordToken(username, password);
//		try {
//			subject.login(token);
//		} catch (Exception e) {
//			e.printStackTrace();
//			return "login";
//		}
//		return "index";
//	}



}