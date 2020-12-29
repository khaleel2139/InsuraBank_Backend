package com.insura.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Service;

@Service
public interface EmailService {

	public void sendEmail(SimpleMailMessage email);
	
	public void sendMailWithInlineResources(String toAddress, String subject, String body);
	
}
