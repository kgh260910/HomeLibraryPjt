package com.home.library.admin.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminMemberService {
	
	final private String CLASS_NAME = "[AdminMemberService] ";
	
	final private AdminMemberDao adminMemberDao;
	
	@Autowired
	public AdminMemberService(AdminMemberDao adminMemberDao) {
		this.adminMemberDao = adminMemberDao;
	}

	public int creatAccountConfirm(AdminMemberDto adminMemberDto) {
		System.out.println(CLASS_NAME.concat("creatAccountConfirm()"));
		
		// 아이디 중복 체크
		boolean isMember = adminMemberDao.isAdminMember(adminMemberDto.getA_m_id());
		
		int result = 0;
		
		// 회원 가입
		if (!isMember) {
			result = adminMemberDao.insertAdminAccount(adminMemberDto);
			
		}
	}
	
}
