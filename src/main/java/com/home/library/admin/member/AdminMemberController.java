package com.home.library.admin.member;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/member")
public class AdminMemberController {
	
	final private String CLASS_NAME = "[AdminMemberController] ";
	
	final private AdminMemberService adminMemberService;
	
	public AdminMemberController(AdminMemberService adminMemberService) {
		this.adminMemberService = adminMemberService;
	}
	
	/*
	 * 회원가입 양식
	 */
	@GetMapping("/createAccountForm")
	public String createAccountForm() {
		System.out.println(CLASS_NAME.concat("createAccountForm()"));
		
		String nextPage = "admin/member/create_account_form";
		
		return nextPage;
	}
	
	/*
	 * 회원가입 확인
	 */
	@PostMapping("/createAccountConfirm")
	public String createAccountConfirm(AdminMemberDto adminMemberDto) {
		System.out.println(CLASS_NAME.concat("createAccountConfirm()"));
		
		String nextPage = "admin/member/create_account_ok";
		
		int result = adminMemberService.creatAccountConfirm(adminMemberDto);
		if (result <= AdminMemberService.ADMIN_ACCOUNT_ALREADY_EXIST)
			nextPage = "admin/member/create_account_ng";
		
		return nextPage;
	}
	
	/*
	 * 로그인 양식
	 */
	@GetMapping("/loginForm")
	public String loginForm() {
		System.out.println(CLASS_NAME.concat("loginForm()"));
		
		String nextPage = "admin/member/login_form";
		
		return nextPage;
	}
}
