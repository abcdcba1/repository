package com.example.abc.comment.dto.find;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommentFindRequestDTO {
    private int postSeq;
    private int commentSeq;
    private String email;
    private String content;
}