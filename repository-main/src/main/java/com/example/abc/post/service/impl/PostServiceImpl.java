package com.example.abc.post.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.abc.post.dto.edit.PostEditRequestDTO;
import com.example.abc.post.dto.find.PostFindAllRequestDTO;
import com.example.abc.post.dto.find.PostFindResponseDTO;
import com.example.abc.post.dto.write.PostWriteRequestDTO;
import com.example.abc.post.dto.write.PostWriteResponseDTO;
import com.example.abc.post.mapper.PostMapper;
import com.example.abc.post.service.PostService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService{

    private final PostMapper postMapper;

    @Override
    public PostWriteResponseDTO write(PostWriteRequestDTO request) {

        PostWriteResponseDTO response = PostWriteResponseDTO.builder()
        .email(request.getEmail())
        .title(request.getTitle())
        .content(request.getContent())
        .build();

        int affectedRowsCount = this.postMapper.insert(response); // insert

        if (affectedRowsCount > 0) {
            return  response;
        }
        else {
            return null;
        }
    }

    @Override
    public PostFindResponseDTO find(int postSeq) {
        PostFindResponseDTO response = this.postMapper.select(postSeq);

        return response;
    }

    @Override
    public List<PostFindResponseDTO> findAll(PostFindAllRequestDTO postListRequestDTO) {

        List<PostFindResponseDTO> result = this.postMapper.selectAll(postListRequestDTO);
        
        return result;

    }


    @Override
    public boolean edit(PostEditRequestDTO postEditRequestDTO) {

        if(checkEmail(postEditRequestDTO)) {
            int affectedRowsCount = this.postMapper.update(postEditRequestDTO);
            return affectedRowsCount > 0;
        }
        else {
            return false;
        }

    }

    @Override
    public boolean remove(PostEditRequestDTO postEditRequestDTO) {

        if(checkEmail(postEditRequestDTO)) {
            int affectedRowsCount = this.postMapper.delete(postEditRequestDTO.getPostSeq());
            return affectedRowsCount > 0;
        }
        else {
            return false;
        }

    }

    public boolean checkEmail(PostEditRequestDTO postEditRequestDTO) {

        String requesterEmail = postEditRequestDTO.getEmail();
        String writerEmail = (String)this.postMapper.select(postEditRequestDTO.getPostSeq()).getEmail();

        return requesterEmail.equals(writerEmail) ? true : false;

    }

    @Override
    public int countAll() {
        return this.postMapper.countAll();
    }
    
}
