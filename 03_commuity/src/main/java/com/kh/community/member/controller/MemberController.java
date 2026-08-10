package com.kh.community.member.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
/*
 * 회원 관련 화면이동 폼처리 등을 담당할 컨트롤러
 */
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

import com.kh.community.member.model.dto.MemberDTO;

@Controller
@RequestMapping("/member")
public class MemberController {
	//화면이동 요청
	@GetMapping("/join")
	public String joinForm() {
		return "member/join";
	}
	@PostMapping("/join")
	public String join(@ModelAttribute MemberDTO member, MultipartFile profileImage) {
		
		System.out.println(member);
		System.out.println(profileImage);
		return "redirect:/member/join";
		
	}

}
