package com.develop.service1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class Service1Controller {
	@GetMapping("/app1/hello")
	public String hello() {
		return "Hello From Service 1";
	}

}