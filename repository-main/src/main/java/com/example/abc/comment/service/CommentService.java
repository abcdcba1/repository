package com.example.abc.comment.service;

import java.util.List;

import com.example.abc.comment.dto.edit.CommentEditRequestDTO;
import com.example.abc.comment.dto.find.CommentFindAllRequestDTO;
import com.example.abc.comment.dto.find.CommentFindResponseDTO;
import com.example.abc.comment.dto.write.CommentWriteResponseDTO;
import com.example.abc.comment.dto.write.CommentWriteRequestDTO;

public interface CommentService {

    CommentWriteResponseDTO write(CommentWriteRequestDTO commentWriteRequestDTO);

    CommentFindResponseDTO find(int commentSeq);

    List<CommentFindResponseDTO> findAll(CommentFindAllRequestDTO commentFindAllRequestDTO);

    int countAll();

    boolean edit(CommentEditRequestDTO commentEditRequestDTO);

    boolean remove(CommentEditRequestDTO commentEditRequestDTO);

}
