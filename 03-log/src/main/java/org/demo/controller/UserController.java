package org.demo.controller;

import org.demo.model.User;
import org.demo.server.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 跟踪此service 最后的mapper为注解sql
 */
@RestController
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@RequestMapping("/getUsers")
	public List<User> getUsers() {
		List<User> users=userService.getAll();
		return users;
	}

    
}