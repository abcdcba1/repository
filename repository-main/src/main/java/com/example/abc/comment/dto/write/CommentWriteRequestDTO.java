package com.example.abc.comment.dto.write;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommentWriteRequestDTO {
    private int postSeq;
    private String email;
    private String content;
}