package com.example.abc.comment.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.abc.comment.dto.edit.CommentEditRequestDTO;
import com.example.abc.comment.dto.find.CommentFindAllRequestDTO;
import com.example.abc.comment.dto.find.CommentFindResponseDTO;
import com.example.abc.comment.dto.write.CommentWriteResponseDTO;
import com.example.abc.comment.dto.write.CommentWriteRequestDTO;
import com.example.abc.comment.mapper.CommentMapper;
import com.example.abc.comment.service.CommentService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentMapper commentMapper;

    @Override
    public CommentWriteResponseDTO write(CommentWriteRequestDTO request) {
        CommentWriteResponseDTO dto = CommentWriteResponseDTO.builder()
                .postSeq(request.getPostSeq())
                .email(request.getEmail())
                .content(request.getContent())
                .build();

        int rows = this.commentMapper.insert(dto);
        return rows > 0 ? dto : null;
    }

    @Override
    public CommentFindResponseDTO find(int commentSeq) {
        return this.commentMapper.select(commentSeq);
    }

    @Override
    public List<CommentFindResponseDTO> findAll(CommentFindAllRequestDTO request) {
        return this.commentMapper.selectAll(request);
    }

    @Override
    public boolean edit(CommentEditRequestDTO dto) {
        if (!checkEmail(dto)) return false;
        return this.commentMapper.update(dto) > 0;
    }

    @Override
    public boolean remove(CommentEditRequestDTO dto) {
        if (!checkEmail(dto)) return false;
        return this.commentMapper.delete(dto.getCommentSeq()) > 0;
    }

    private boolean checkEmail(CommentEditRequestDTO dto) {
        CommentFindResponseDTO original = this.commentMapper.select(dto.getCommentSeq());
        if (original == null) return false;
        return dto.getEmail().equals(original.getEmail());
    }

    @Override
    public int countAll() {
        return this.commentMapper.countAll();
    }
}