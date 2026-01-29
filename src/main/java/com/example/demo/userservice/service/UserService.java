package com.example.demo.userservice.service;

import com.example.demo.userservice.dto.LoginRequest;
import com.example.demo.userservice.dto.LoginResponse;
import com.example.demo.userservice.dto.RegisterRequest;
import com.example.demo.userservice.entity.User;

public interface UserService {
	
	String register(RegisterRequest request);
	
	LoginResponse login(LoginRequest request);
	
	User getUserById(long Id);
	
	void updateTrainerForUser(Long usreId,Long trainerId);
	

}
