package com.home.library.user.member;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
	
	@GetMapping("/createAccountForm")
	public String createAccountForm() {
		System.out.println(CLASS_NAME.concat("createAccountForm()"));
		
		String nextPage = "user/member/create_account_form";
		
		return nextPage;
		
	}
	
	@PostMapping("/createAccountConfirm")
    // setter 덕에 input의 데이터들이 들어온다.
	public String createAccountConfirm(UserMemberDto userMemberDto) {
	System.out.println(CLASS_NAME.concat("createAccountConfirm()"));
	
	String nextPage = "user/member/create_account_ok";
	
	int result = userMemberService.createAccountConfirm(userMemberDto);
	if (result <= UserMemberServiceImpl.USER_ACCOUNT_ALREADY_EXIST) 
	nextPage = "user/member/create_account_ng";
	
	return nextPage;

	}
	
	@GetMapping("/loginForm")
	public String loginForm() {
		System.out.println(CLASS_NAME.concat("loginForm()"));
		
		String nextPage = "user/member/login_form";
		
		return nextPage;
		
	}
	
}
