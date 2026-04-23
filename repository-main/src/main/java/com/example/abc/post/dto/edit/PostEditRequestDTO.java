package com.example.abc.post.dto.edit;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostEditRequestDTO {
    private int postSeq;
    private String email;
    private String title;
    private String content;
}
