package com.kh.community.member.service;
/*
 * 서비스 인터페이스
 * 
 * 컨트롤러는 무엇을 할지만 알면되고 어떻게 하는지 몰라도됨
 * 인터페이스와 구현체를 분리해서 구현체가 변경되어야 할때
 * 인터페이스는 그대로 두고 구현체만 변경
 */

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

import com.kh.community.member.model.dto.MemberDTO;

public interface MemberService {

	void join(MemberDTO member, MultipartFile profileImage) throws IOException;
	
	boolean isMemberIdCheck(String memberId);
	
	MemberDTO login(String memberId, String memberPwd);
	
	void withdraw(String memberId);
	
}
