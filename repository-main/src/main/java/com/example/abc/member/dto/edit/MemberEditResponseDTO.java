package com.example.abc.member.dto.edit;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class MemberEditResponseDTO {
    private int memberSeq;
    private String email;
    private String password;

    @Builder
    public MemberEditResponseDTO(int memberSeq, String email, String password) {
        this.memberSeq = memberSeq;
        this.email = email;
        this.password = password;
    }
}
