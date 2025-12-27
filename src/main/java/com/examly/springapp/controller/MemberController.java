package com.examly.springapp.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.examly.springapp.model.Member;
import com.examly.springapp.service.MemberService;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Member> create(@RequestBody Member m) {
        return new ResponseEntity<>(service.createMember(m), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public Member getById(@PathVariable int id) {
        return service.getMemberById(id);
    }

    @PutMapping("/{id}")
    public Member update(@PathVariable int id, @RequestBody Member m) {
        return service.updateMember(id, m);
    }

    @GetMapping("/page/{page}/{size}")
    public List<Member> pagination(@PathVariable int page, @PathVariable int size) {
        return service.getMembersByPage(page, size);
    }
}

