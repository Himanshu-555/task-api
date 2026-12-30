package com.himanshu.taskapi.controller;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
	@GetMapping("/api/hello")
	 public Map<String, String> hello(
	 @RequestParam(defaultValue = "Bhai") String name) {
	 return Map.of("message", "Hello, " + name + "!");
	 }
	@GetMapping("/api/greeting")
	public Map<String,String> Greeting(@RequestParam(defaultValue = "Developer") String message)
	{
		return Map.of("greeting", "Hello, " + message + "!");
	}
}