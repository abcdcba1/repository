package com.example.abc.member.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.example.abc.member.dto.edit.MemberEditRequestDTO;
import com.example.abc.member.dto.find.MemberFindResponseDTO;
import com.example.abc.member.dto.write.MemberWriteResponseDTO;

import java.util.Optional;

@Mapper
public interface MemberMapper {
    int insert(MemberWriteResponseDTO member); // join

    Optional<MemberFindResponseDTO> select(String email); // login

    int update(MemberEditRequestDTO member); // edit

    int delete(MemberEditRequestDTO member); // withdraw
}