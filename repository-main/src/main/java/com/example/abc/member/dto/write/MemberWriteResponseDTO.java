package com.example.abc.member.dto.write;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MemberWriteResponseDTO {
    private Long memberSeq; // Mapper InterfaceでmemberSeq入れられる
    private String email;
    private String password;

    @Builder
    public MemberWriteResponseDTO(Long memberSeq, String email, String password) {
        this.memberSeq = memberSeq;
        this.email = email;
        this.password = password;
    }
}