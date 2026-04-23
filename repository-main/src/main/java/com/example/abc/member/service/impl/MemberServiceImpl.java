package com.example.abc.member.service.impl;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.abc.member.dto.write.MemberWriteResponseDTO;
import com.example.abc.member.dto.edit.MemberEditRequestDTO;
import com.example.abc.member.dto.edit.MemberEditResponseDTO;
import com.example.abc.member.dto.find.MemberFindRequestDTO;
import com.example.abc.member.dto.find.MemberFindResponseDTO;
import com.example.abc.member.dto.write.MemberWriteRequestDTO;
import com.example.abc.member.mapper.MemberMapper;
import com.example.abc.member.service.MemberService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService, UserDetailsService{

    private final MemberMapper memberMapper;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Override
    public MemberWriteResponseDTO write(MemberWriteRequestDTO request) {

        MemberWriteResponseDTO memberWriteResponseDTO = MemberWriteResponseDTO.builder()
            .email(request.getEmail())
            .password(bCryptPasswordEncoder.encode(request.getPassword()))
            .build();

        int affectedRows = memberMapper.insert(memberWriteResponseDTO);

        if(affectedRows > 0) {
            return memberWriteResponseDTO;
        }
        else {
            return null;
        }
    }

    @Override
    public MemberFindResponseDTO find(MemberFindRequestDTO request) {
        return memberMapper.select(request.getEmail())
                .orElse(null); 
    }

    @Override
    public MemberEditResponseDTO edit(MemberEditRequestDTO request) {
        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            request.setPassword(bCryptPasswordEncoder.encode(request.getPassword()));
        }

        // Get member's Seq
        int memberSeq = memberMapper.select(request.getEmail())
                .orElse(null).getMemberSeq(); 

        MemberEditResponseDTO memberEditResponseDTO = MemberEditResponseDTO.builder()
            .memberSeq(memberSeq)
            .email(request.getEmail())
            .password(bCryptPasswordEncoder.encode(request.getPassword()))
            .build();

        int affectedRows = memberMapper.update(request);
        
        if (affectedRows > 0) {
            MemberEditResponseDTO response = memberEditResponseDTO;
            return response;
        }
        else {
            return null;
        }
    }

    @Override
    public String remove(MemberEditRequestDTO request) {
        int affectedRows = memberMapper.delete(request);
    
        if (affectedRows > 0) {
            return "Success";
        }
        else {
            return "failed";
        }
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException { // Find member's email and take user info
        return memberMapper.select(email)
            .orElseThrow(() -> new UsernameNotFoundException(email + " : Can not find member"));
    }
}