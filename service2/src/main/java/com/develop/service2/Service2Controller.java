package com.develop.service2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
	class Service2Controller {
	@GetMapping("/app2/hello")
	public String hello() {
		return "Hello From Service 2";
	}
}