package com.example.abc.comment.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.example.abc.comment.dto.edit.CommentEditRequestDTO;
import com.example.abc.comment.dto.find.CommentFindAllRequestDTO;
import com.example.abc.comment.dto.find.CommentFindResponseDTO;
import com.example.abc.comment.dto.write.CommentWriteResponseDTO;

@Mapper
public interface CommentMapper {
    int insert(CommentWriteResponseDTO commentWriteResponseDTO);
    CommentFindResponseDTO select(@Param("commentSeq") int commentSeq);
    List<CommentFindResponseDTO> selectAll(CommentFindAllRequestDTO commentFindAllRequestDTO);
    int update(CommentEditRequestDTO commentEditRequestDTO);
    int delete(@Param("commentSeq") int commentSeq);
    int countAll();
}