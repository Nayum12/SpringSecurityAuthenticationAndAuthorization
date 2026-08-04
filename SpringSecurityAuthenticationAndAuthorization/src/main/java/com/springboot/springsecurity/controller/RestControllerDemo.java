package com.springboot.springsecurity.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RestControllerDemo {
	@GetMapping("/show")
	public Map<String ,String> showData(){
		Map<String,String> responce = new HashMap<>();
		responce.put("message", "hello");
		responce.put("role", "user");
		return responce;
	}
	@GetMapping("/dontshow")
	public Map<String ,String> dontShowData(){
		Map<String,String> responce = new HashMap<>();
		responce.put("message", "hello");
		responce.put("role", "admin");
		return responce;
	}
}
