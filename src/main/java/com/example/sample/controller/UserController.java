package com.example.sample.controller;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sample.model.UserEntity;
import com.example.sample.repository.UserRepository;



@RestController
@RequestMapping("/api/users")
public class UserController {
	
	@Autowired
	private UserRepository userRepository;
	
	@GetMapping
	public List<UserEntity> getUsers(){
		return userRepository.findAll();
	}
	@PostMapping
	public UserEntity createUsers(@RequestBody UserEntity user){
		System.out.println("user data:"+user.getName()+","+user.getEmail());
		return null;
	}
	

}
