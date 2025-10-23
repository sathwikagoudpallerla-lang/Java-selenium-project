package com.example.SeleniumPractiseProject.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("student")
public class UserController {
	
	private List<String>users=new ArrayList<>(List.of("sai","sunny"));
	
	@PostMapping("add/user")
	public ResponseEntity<String> addUser(@RequestBody String user){
		users.add(user); 

		return  ResponseEntity.status(HttpStatus.CREATED).body("user add successfully "+users);
		
	}

}
