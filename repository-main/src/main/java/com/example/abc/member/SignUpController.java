package com.example.abc.member;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.abc.member.dto.write.MemberWriteRequestDTO;
import com.example.abc.member.dto.write.MemberWriteResponseDTO;
import com.example.abc.member.service.MemberService;

@Controller
class SignUpViewController {
    @GetMapping("/member/signup")
    public String signupPage() {
        return "member/signup";
    }
}
@RestController
@RequiredArgsConstructor
@RequestMapping("/member")
public class SignUpController {
    private final MemberService memberService;

    @PostMapping("/signup")
    public MemberWriteResponseDTO signup(@RequestBody MemberWriteRequestDTO request) {
        MemberWriteResponseDTO memberWriteResponseDTO = memberService.write(request);

        return memberWriteResponseDTO;
    }
}