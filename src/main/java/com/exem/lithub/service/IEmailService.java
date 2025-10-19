package com.exem.lithub.service;

public interface IEmailService {

	void sendVerificationEmail(String to, String token);
	
}
