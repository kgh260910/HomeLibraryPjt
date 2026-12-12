package com.home.library.admin.member;

import org.springframework.web.bind.annotation.RequestMapping;

public class AdminMemberController {
	
	/*
	 * 회원가입 양식
	 */
	@RequestMapping("/admin/member/createAccountForm")
	public String createAccountForm() {
		
		String nextPage = "admin/member/create_account_form";
		
		return nextPage;
	}

}
