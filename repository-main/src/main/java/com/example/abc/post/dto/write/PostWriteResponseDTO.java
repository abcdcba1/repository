package com.example.abc.post.dto.write;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class PostWriteResponseDTO {
    private int postSeq;
    private String email;
    private String title;
    private String content;

    @Builder
    public PostWriteResponseDTO(int postSeq, String email, String title, String content) {
        this.postSeq = postSeq;
        this.email = email;
        this.title = title;
        this.content = content;
    }
}
