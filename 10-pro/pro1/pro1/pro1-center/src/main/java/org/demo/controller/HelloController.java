package org.demo.controller;

import org.demo.base.mode.ResString;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	@GetMapping("/test")
	public ResString test() {

		return null;

	}


}