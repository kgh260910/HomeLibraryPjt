package com.home.library.user.member;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user/member")
public class UserMemberController {
	
	final private String CLASS_NAME = "[UserMemberController] ";

	final private UserMemberServiceImpl userMemberService;
	
	// 생성자 주입
	public UserMemberController(UserMemberServiceImpl userMemberService) {
		this.userMemberService = userMemberService;
		
	}
	
}
