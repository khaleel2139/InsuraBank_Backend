package com.insura.serviceImpl;

import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.insura.config.JwtTokenUtil;
import com.insura.model.JwtRequest;
import com.insura.model.Responce;
import com.insura.model.User;
import com.insura.model.UserDetails;
import com.insura.repos.UserRepository;
import com.insura.service.EmailService;
import com.insura.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private EntityManager entityManager;

	@Autowired
	private JwtTokenUtil jwtTokenUtil;

	@Autowired
	UserDetails userDetails;

	@Autowired
	Responce responce;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	AuthenticationManager authenticationManager;

	@Autowired
	EmailService emailService;

	public Responce saveUser(User user) {

		try {
			User userExist = userRepository.findByEmail(user.getEmail());
			Object message = null;
			if (userExist == null) {
				User userdata = userRepository.save(user);
				message = "User Created Successfully";
				SimpleMailMessage mailMessage = new SimpleMailMessage();
				mailMessage.setTo(user.getEmail());
				mailMessage.setSubject("Complete Registration!");
				mailMessage.setFrom("khaleelqa2015@gmail.com");
				mailMessage.setText("To confirm your account, please click here : ");
				emailService.sendEmail(mailMessage);
				responce.setStatusCode(200);
				responce.setError(false);
				responce.setResult(message);
				return responce;
			} else {
				message = "Email Already Exist";
				responce.setStatusCode(400);
				responce.setError(true);
				responce.setResult(message);
				return responce;
			}

		} catch (Exception e) {
			responce.setStatusCode(500);
			responce.setError(true);
			responce.setResult("Internal Server Error");
			return responce;
		}
	}

	@Override
	public Responce authenticate(JwtRequest request) {
		Object message = null;
		User user = userRepository.findByEmail(request.getUsername());
		try {
			if (user == null) {
				message = "User Not Exist";
				responce.setStatusCode(400);
				responce.setError(true);
				responce.setResult(message);
				return responce;
			} else if (!user.equals(null) && !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
				message = "Invalid Credentials";
				responce.setStatusCode(400);
				responce.setError(true);
				responce.setResult(message);
				return responce;
			} else if (!user.equals(null) && passwordEncoder.matches(request.getPassword(), user.getPassword())) {
				userDetails.setFirstname(user.getFirstname());
				userDetails.setLastname(user.getLastname());
				userDetails.setEmail(user.getEmail());
				userDetails.setToken(jwtTokenUtil.generateToken(user));
				responce.setStatusCode(200);
				responce.setError(false);
				responce.setResult(userDetails);
				return responce;
			} else {
				message = "Internal Server Error";
				responce.setStatusCode(500);
				responce.setError(true);
				responce.setResult(userDetails);
				return responce;
			}
		} catch (Exception e) {
			message = "Internal Server Error";
			responce.setStatusCode(500);
			responce.setError(true);
			responce.setResult(userDetails);
			System.out.println(responce);
			return responce;
		}

	}

}
