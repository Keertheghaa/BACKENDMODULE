package com.restapi.RestAPI;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	@GetMapping("/HELLO")
	public String welcome(@RequestParam(value="name",defaultValue="Java")String name) {
		return "Hello " + name;
	}
	@GetMapping("/greet/{name}")
	public String Greet(@PathVariable String name) {
		return "HELLO,"+name;
	}
	

}
