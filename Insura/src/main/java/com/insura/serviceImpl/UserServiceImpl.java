package com.insura.serviceImpl;

import java.util.Collections;
import javax.transaction.Transactional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.AnnotationConfiguration;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.insura.config.JwtTokenUtil;
import com.insura.model.ForgotPassword;
import com.insura.model.JwtRequest;
import com.insura.model.Responce;
import com.insura.model.Role;
import com.insura.model.RoleName;
import com.insura.model.TokenData;
import com.insura.model.User;
import com.insura.model.UserDetails;
import com.insura.repos.RoleRepository;
import com.insura.repos.UserRepository;
import com.insura.service.EmailService;
import com.insura.service.UserService;
import com.insura.util.UUIDGenerator;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private JwtTokenUtil jwtTokenUtil;

	@Autowired
	UserDetails userDetails;

	@Autowired
	TokenData tokenData;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	AuthenticationManager authenticationManager;

	@Autowired
	EmailService emailService;

	@Autowired
	RoleRepository roleRepository;

	@Transactional
	public Responce saveUser(User user) {

		try {
			boolean userExist = userRepository.existsByEmail(user.getEmail());
			if (!userExist) {
				String uuid = UUIDGenerator.gernerateUid().toString();
				user.setUuid(uuid);
				Role userRole = roleRepository.findByName(RoleName.ROLE_USER);
				user.setRoles(Collections.singleton(userRole));
				User userdata = userRepository.save(user);
				String btnURL = "http://localhost:4200/ConfirmAccount/id=" + uuid;
				emailService.sendMailWithInlineResources(user.getEmail(), "Insura- Complete Your Registration",
						"<div style='font-family:Roboto,sans-serif'><div style='padding-left:30px;padding-right:30px;margin-top:20px'><div style='padding-left:30px;padding-right:30px;border:1px solid black;border-radius:15px'><h4 style='font-size:30px;font-weight:100;color:#16498f;margin-bottom:1rem'>Complete Your Registration</h4><h5 style='color:#4f4f4f;font-size:20px;font-weight:bold;margin-bottom:1rem;margin-top:1.6rem'>Hi "
								+ userdata.getFirstname() + " " + userdata.getLastname()
								+ ",</h5><p style='color:#828282;font-size:16px;font-weight:500;'>Thanks For Signup with Insura, You have one step left to complete your Registration </p><p style='color:#828282;font-size:16px;font-weight:500'>ClickHere to Complete your Registration</p><div style='padding-top:25px;padding-bottom:15px;'><a href='"
								+ btnURL
								+ "' type='submit' target='_blank' style='text-decoration:none;cursor:pointer;color:#fff;background-color:#0EB79F;padding:15px 23px 15px 23px;border:1px solid #0EB79F;font-weight:bold;font-size:15px;border-radius:3px;'>Complete</a></div><p style='color:#828282;font-size:16px;font-weight:500;margin-top:1.5rem;margin-bottom:1.2rem'>Please do not reply to this email.</p><p style='color:#828282;font-size:16px;font-weight:500;margin-bottom:0.2rem;margin-top:0.2rem'>Insura tech.</p></div></div></div>");
				return new Responce(200, false, "User Created Successfully");
			} else {
				return new Responce(400, true, "Email Already Exist");
			}

		} catch (Exception e) {
			return new Responce(500, true, "Internal Server Error");
		}
	}

	@Override
	public Responce authenticate(JwtRequest request) {
//		Optional<User> userExist = userRepository.findByEmail(request.getUsername());
//		
//		User user = userExist.get();
//		
//		try {
//			if (userExist == null) {
//				return new Responce(400, true, "User Not Exist");
//			} else if (!user.equals(null) && !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
//				return new Responce(400, true, "Invalid Credentials");
//			} else if (!user.equals(null) && passwordEncoder.matches(request.getPassword(), user.getPassword())) {
//				userDetails.setFirstname(user.getFirstname());
//				userDetails.setLastname(user.getLastname());
//				userDetails.setEmail(user.getEmail());
//				String token = jwtTokenUtil.generateToken(user);
//				userDetails.setToken(token);
//				user.setToken(token);
//				return new Responce(200, false, userDetails);
//			} else {
//				return new Responce(500, true, "Internal Server Error");
//			}
//		} catch (Exception e) {
//			return new Responce(500, true, "Internal Server Error");
//		}
		try {
			Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

			SecurityContextHolder.getContext().setAuthentication(authentication);
			String jwt = jwtTokenUtil.generateToken(authentication);
			tokenData.setToken(jwt);
			return new Responce(200, false, tokenData);
		} catch (UsernameNotFoundException e) {
			return new Responce(400, true, "User not found");
		} catch (BadCredentialsException e) {
			return new Responce(400, true, "Bad Credentials");
		} catch (Exception e) {
			return new Responce(500, true, "Internal server error");
		}

	}

	@Override
	public Responce confirmUser() {

		return null;
	}

	@Override
	public Responce forgotPassword(ForgotPassword fgtPassword) {
		try {
			User user = userRepository.findByEmail(fgtPassword.getEmail());
			if (user != null) {
				String btnURL = "http://localhost:4200/ResetPassword/id=" + user.getUuid();
				emailService.sendMailWithInlineResources(user.getEmail(), "Insura- Reset your password",
						"<div style='font-family:Roboto,sans-serif'><div style='padding-left:30px;padding-right:30px;margin-top:20px'><div style='padding-left:30px;padding-right:30px;border:1px solid black;border-radius:15px'><h4 style='font-size:30px;font-weight:100;color:#16498f;margin-bottom:1rem'>Reset Your Password</h4><h5 style='color:#4f4f4f;font-size:20px;font-weight:bold;margin-bottom:1rem;margin-top:1.6rem'>Hi "
								+ user.getFirstname() + " " + user.getLastname()
								+ ",</h5><p style='color:#828282;font-size:16px;font-weight:500;'>Reset your password within 15 days, otherwise your account is locked permenently. </p><p style='color:#828282;font-size:16px;font-weight:500'>ClickHere to reset your password</p><div style='padding-top:25px;padding-bottom:15px;'><a href='"
								+ btnURL
								+ "' type='submit' target='_blank' style='text-decoration:none;cursor:pointer;color:#fff;background-color:#0EB79F;padding:15px 23px 15px 23px;border:1px solid #0EB79F;font-weight:bold;font-size:15px;border-radius:3px;'>Complete</a></div><p style='color:#828282;font-size:16px;font-weight:500;margin-top:1.5rem;margin-bottom:1.2rem'>Please do not reply to this email.</p><p style='color:#828282;font-size:16px;font-weight:500;margin-bottom:0.2rem;margin-top:0.2rem'>Insura tech.</p></div></div></div>");
				return new Responce(200, false, "Email sent Successfully.");
			} else {
				return new Responce(400, true, "Email not registered");
			}

		} catch (Exception e) {
			return new Responce(500, true, "Internal Server Error");
		}

	}
	
	@Override
	public int saveUserData(User user) {
		try {
			Configuration con = new Configuration().configure("hiberenate.cfg.xml").addAnnotatedClass(User.class).addAnnotatedClass(Role.class);
			ServiceRegistry reg = new StandardServiceRegistryBuilder().applySettings(con.getProperties()).build();
			SessionFactory sf = con.buildSessionFactory(reg);
			Session session = sf.openSession();
			String uuid = UUIDGenerator.gernerateUid().toString();
//			user.setId(1111);
			user.setUuid(uuid);
			user.setEmail(user.getEmail());
			Role userRole = roleRepository.findByName(RoleName.ROLE_USER);
			user.setRoles(Collections.singleton(userRole));
			Transaction tx = session.beginTransaction();
//			session.save(user);
			
			User user1 = session.get(User.class, 1);
			System.out.println(user1);
			tx.commit();
			session.close();
			sf.close();
			return 1;
		} catch (Exception e) {
			return 0;
			// TODO: handle exception
		}
	}
}
