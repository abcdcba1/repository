package com.example.abc.post.service;

import java.util.List;

import com.example.abc.post.dto.edit.PostEditRequestDTO;
import com.example.abc.post.dto.find.PostFindAllRequestDTO;
import com.example.abc.post.dto.find.PostFindResponseDTO;
import com.example.abc.post.dto.write.PostWriteRequestDTO;
import com.example.abc.post.dto.write.PostWriteResponseDTO;

public interface PostService {

    PostWriteResponseDTO write(PostWriteRequestDTO postSaveRequestDTO);

    PostFindResponseDTO find(int postSeq);

    List<PostFindResponseDTO> findAll(PostFindAllRequestDTO postListRequestDTO);

    int countAll();

    boolean edit(PostEditRequestDTO postEditRequestDTO);

    boolean remove(PostEditRequestDTO postEditRequestDTO);
    
}
