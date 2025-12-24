package com.model;

public class Member {
    private int memberId;
    private String name;
    private String email;
    private boolean active;

    public Member(int memberId, String name, String email, boolean active){
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.active = active;
    }

    @Override
    public String toString(){
        return "Member Name: "+name+" , email: "+email+" , active: "+active;
    }

    public int getMemberId(){
        return memberId;
    }

    public boolean isActive(){
        return active;
    }

    public void markAsActive(){
        active = true;
    }

    public void markAsInactive(){
        active = false;
    }
}
