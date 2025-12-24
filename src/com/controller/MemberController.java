package com.controller;

import com.model.Member;
import com.service.MemberService;

import java.util.ArrayList;

public class MemberController {
    private MemberService memberService;

    public MemberController(MemberService memberService){
        this.memberService = memberService;
    }

    public void saveMember(String name, String email, boolean active){
        memberService.saveMember(name,email,active);
    }

    public void getAllMembers() {
        ArrayList<Member> members = memberService.getAllMembers();

        if (members.isEmpty()) {
            System.out.println("No members found.");
            return;
        }

        for (Member member : members) {
            System.out.println(member);
        }
    }


    public Member getMemberById(int id){
        return memberService.getMemberById(id);
    }
}
