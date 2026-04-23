package com.example.abc.comment.dto.edit;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommentEditRequestDTO { // Request and Response
    private int postSeq;
    private int commentSeq;
    private String email;
    private String content;
}