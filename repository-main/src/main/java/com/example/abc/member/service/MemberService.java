package com.example.abc.member.service;

import com.example.abc.member.dto.edit.MemberEditRequestDTO;
import com.example.abc.member.dto.edit.MemberEditResponseDTO;
import com.example.abc.member.dto.find.MemberFindRequestDTO;
import com.example.abc.member.dto.find.MemberFindResponseDTO;
import com.example.abc.member.dto.write.MemberWriteRequestDTO;
import com.example.abc.member.dto.write.MemberWriteResponseDTO;

public interface MemberService {
    public MemberWriteResponseDTO write(MemberWriteRequestDTO request);

    public MemberFindResponseDTO find(MemberFindRequestDTO request);

    public MemberEditResponseDTO edit(MemberEditRequestDTO request);

    public String remove(MemberEditRequestDTO request);
}