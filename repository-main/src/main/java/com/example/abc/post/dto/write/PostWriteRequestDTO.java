package com.example.abc.post.dto.write;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class PostWriteRequestDTO {
    String email;
    String title;
    String content;

    @Builder
    public PostWriteRequestDTO(String email, String title, String content) {
        this.email = email;
        this.title = title;
        this.content = content;
    }
}
