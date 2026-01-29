package com.example.demo.userservice.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.userservice.dto.LoginRequest;
import com.example.demo.userservice.dto.LoginResponse;
import com.example.demo.userservice.dto.RegisterRequest;
import com.example.demo.userservice.entity.User;
import com.example.demo.userservice.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
	
	private final UserService userService;
	
	@PostMapping("/register")
	public String register(@Valid @RequestBody RegisterRequest registerRequest)
	{
		return userService.register(registerRequest);
	}
	
	@PostMapping("/login")
	public LoginResponse login(@RequestBody LoginRequest loginRequest)
	{
		return userService.login(loginRequest);
	}
	
	@GetMapping("/{id}")
	public User getUser(@PathVariable Long id) {
		return userService.getUserById(id);
	}
	
	@PutMapping("/{id}/trainer/{trainerId}")
	public String updateTrainerId(@PathVariable Long id, @PathVariable Long trainerId) {

	    userService.updateTrainerForUser(id, trainerId);
	    return "Trainer ID updated successfully";
	}


}
