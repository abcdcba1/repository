package com.example.abc.member;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.abc.member.dto.edit.MemberEditRequestDTO;
import com.example.abc.member.service.MemberService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/member")
public class EditController {

    private final MemberService memberService;

    @GetMapping("/edit")
    public String getEdit() {
        return "/member/edit";
    }
    @PostMapping("/edit")
    public String postEdit(MemberEditRequestDTO request) {
        memberService.edit(request);
        return "redirect:/post/findall";
    }

    @GetMapping("/withdraw")
    public String getWithdraw() {
        return "member/withdraw";
    }

    @PostMapping("/withdraw")
    public String postWithdraw(MemberEditRequestDTO request) {
        memberService.remove(request);
        return "redirect:/member/logout";
    }

}
