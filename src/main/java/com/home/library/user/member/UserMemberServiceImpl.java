package com.home.library.user.member;

import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserMemberServiceImpl implements UserMemberService{
	
	final private String CLASS_NAME = "[UserMemberService] ";
	
	final private UserMemberDao userMemberDao;
	final private PasswordEncoder passwordEncoder;
	final private JavaMailSenderImpl javaMailSenderImpl;
	
	// 생성자 주입
	// @Autowired
	public UserMemberServiceImpl(
			UserMemberDao userMemberDao, 
			PasswordEncoder passwordEncoder,
			JavaMailSenderImpl javaMailSenderImpl) {
		this.userMemberDao = userMemberDao;
		this.passwordEncoder = passwordEncoder;
		this.javaMailSenderImpl = javaMailSenderImpl;
	}

}
