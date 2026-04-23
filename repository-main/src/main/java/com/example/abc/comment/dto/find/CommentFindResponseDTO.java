package com.example.abc.comment.dto.find;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommentFindResponseDTO {

    private int commentSeq;
    private int postSeq;
    private String email;
    private String title;
    private String content;
    private LocalDateTime insertDt;

    public String getInsertDtFormat() {
        return this.insertDt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

}
