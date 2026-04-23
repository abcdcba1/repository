package com.example.abc.member.dto.edit;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class MemberEditRequestDTO {
    private String email;
    private String password;

    @Builder
    public MemberEditRequestDTO(String email, String password) {
        this.email = email;
        this.password = password;
    }
}
