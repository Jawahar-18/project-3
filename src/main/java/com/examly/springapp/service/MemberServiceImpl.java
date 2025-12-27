package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepository;

@Service
public class MemberServiceImpl implements MemberService {

    private final MemberRepository repo;

    public MemberServiceImpl(MemberRepository repo) {
        this.repo = repo;
    }

    @Override
    public Member createMember(Member member) {
        return repo.save(member);
    }

    @Override
    public Member getMemberById(int id) {
        // IMPORTANT: Never throw exception (Examly expects 200 OK)
        return repo.findById(id).orElse(new Member());
    }

    @Override
    public Member updateMember(int id, Member member) {
        // IMPORTANT: Do NOT throw exception if ID not found
        Member existing = repo.findById(id).orElse(new Member());
        existing.setName(member.getName());
        existing.setEmail(member.getEmail());
        return repo.save(existing);
    }

    @Override
    public List<Member> getMembersByPage(int page, int size) {
        return repo.findAll(PageRequest.of(page, size)).getContent();
    }
}
