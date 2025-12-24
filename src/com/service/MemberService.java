package com.service;

import com.model.Member;
import com.repository.MemberRepository;

import java.util.ArrayList;

public class MemberService {
    private MemberRepository memberRepository;
    public MemberService(MemberRepository memberRepository){
        this.memberRepository = memberRepository;
    }

    public void saveMember(String name, String email, boolean active){
        memberRepository.saveMember(name,email,active);
    }

    public ArrayList<Member> getAllMembers(){
        return memberRepository.getAllMembers();
    }

    public Member getMemberById(int id){
        return memberRepository.getMemberById(id);
    }
}
