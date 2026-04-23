package com.example.abc.comment.dto.find;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommentFindAllRequestDTO {
    private Integer postSeq;
    private Integer page = 1;
    private Integer size = 10;

    public int getStartRow() {
        return (page - 1) * size + 1;
    }

    public int getEndRow() {
        return page * size;
    }

    public int getOffset() {
        return (page - 1) * size;
    }

}
