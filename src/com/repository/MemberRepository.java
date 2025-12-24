package com.repository;

import com.model.Member;

import java.util.ArrayList;

public class MemberRepository {
    private ArrayList<Member> membersList = new ArrayList<>();
    private int idCounter = 1;


    public void saveMember(String name, String email, boolean active){
        Member newMember = new Member(idCounter,name,email,active);
        membersList.add(newMember);
        idCounter+=1;
    }

    public ArrayList<Member> getAllMembers(){
        return membersList;
    }

    public Member getMemberById(int id){
        for(Member member: membersList){
            if(member.getMemberId() == id){
                return member;
            }
        }
        return null;
    }
}
