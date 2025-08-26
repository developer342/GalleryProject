package kr.co.example.gallery.member.service;

import kr.co.example.gallery.member.entity.Member;

public interface MemberService {

  void save(String name, String loginId, String loginPw);

  Member find(String loginId, String loginPw);

  Member find(String loginId);
}
