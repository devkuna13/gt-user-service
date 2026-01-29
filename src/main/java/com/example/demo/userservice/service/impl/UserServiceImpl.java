package com.example.demo.userservice.service.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.userservice.dto.LoginRequest;
import com.example.demo.userservice.dto.LoginResponse;
import com.example.demo.userservice.dto.RegisterRequest;
import com.example.demo.userservice.entity.User;
import com.example.demo.userservice.repository.UserRepository;
import com.example.demo.userservice.service.UserService;
import com.example.demo.userservice.util.JwtUtil;
import com.example.demo.userservice.util.PasswordEncoderUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	
	
	private final UserRepository userRepo;
	private final JwtUtil jwtUtil;
	
	
	/* User Registration */
	@Override
	public String register(RegisterRequest request) {
		Optional<User> existingUser = userRepo.findByEmail(request.getEmail());
		if(existingUser.isPresent())
		{
			return "User is already Exist ! Please login 😊";
		}
		
		User user = User.builder()
				.firstName(request.getFirstName())
				.lastName(request.getLastName())
				.email(request.getEmail())
				.password(PasswordEncoderUtil.encode(request.getPassword()))
				.phone(request.getPassword())
				.gender(request.getGender())
				.height(request.getHeight())
				.weight(request.getWeight())
				.role("USER")
				.build();
		userRepo.save(user);
		return "User Registered Successfully ✔️";
	}

	@Override
	public LoginResponse login(LoginRequest request) {
		
		User user = userRepo.findByEmail(request.getEmail()).orElseThrow(()->new RuntimeException("User not found"));
		
		if(!PasswordEncoderUtil.matches(request.getPassword(), user.getPassword()))
		{
			throw new RuntimeException("Invalid Passwor ");
		}
		
		String token = jwtUtil.generateToken(user.getEmail(),user.getRole() , user.getId());
		
		
		return new LoginResponse(token,"Login Success");
	}

	@Override
	public User getUserById(long id) {	
		
		return userRepo.findById(id).orElseThrow(()->new RuntimeException("User not found"));
	}

	@Override
	public void updateTrainerForUser(Long userId, Long trainerId) {

	    User user = userRepo.findById(userId)
	            .orElseThrow(() -> new RuntimeException("User Not found!"));

	    if (trainerId == 0) {
	        user.setTrainerId(null);
	    } else {
	        user.setTrainerId(trainerId);
	    }

	    userRepo.save(user);
	}


}
