package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Member;

public interface MemberService {
    Member createMember(Member member);
    Member updateMember(int id, Member member);
    Member getMemberById(int id);
    List<Member> getMembersByPage(int page, int size);
}

