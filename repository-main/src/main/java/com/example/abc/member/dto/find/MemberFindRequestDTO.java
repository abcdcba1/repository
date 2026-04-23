package com.example.abc.member.dto.find;

import lombok.AccessLevel;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Setter
public class MemberFindRequestDTO {
    private String email;
    private String password;
    
    @Builder
    public MemberFindRequestDTO(String email, String password) {
        this.email = email;
        this.password = password;
    }
}