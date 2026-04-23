package com.example.abc.post.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.abc.post.dto.edit.PostEditRequestDTO;
import com.example.abc.post.dto.find.PostFindAllRequestDTO;
import com.example.abc.post.dto.find.PostFindResponseDTO;
import com.example.abc.post.dto.write.PostWriteResponseDTO;


@Mapper
public interface PostMapper {
    
    int insert(PostWriteResponseDTO postInsertResponseDTO);

    PostFindResponseDTO select(int postSeq);

    List<PostFindResponseDTO> selectAll(PostFindAllRequestDTO postListRequestDTO); // Total post List, Search

    int update(PostEditRequestDTO postEditRequestDTO);

    int delete(int postContSeq);

    int countAll();
}
