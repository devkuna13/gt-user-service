package com.example.demo.userservice.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordEncoderUtil {
	
	private static BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
	
	public static String encode(String rawpassword)
	{
		return encoder.encode(rawpassword);
	}
	
	public static boolean matches(String rawpassword,String encodedPassword)
	{
		return encoder.matches(rawpassword, encodedPassword);
	}

}
