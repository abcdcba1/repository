package com.example.abc.member;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthCheckController {

    @GetMapping("/status")
    public Map<String, Object> getStatus(@AuthenticationPrincipal UserDetails userDetails) {
        Map<String, Object> response = new HashMap<>();

        if (userDetails != null) {
            response.put("isLoggedIn", true);
            response.put("email", userDetails.getUsername());
        } else {
            response.put("isLoggedIn", false);
        }

        return response;
    }
}