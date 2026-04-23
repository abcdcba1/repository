package com.example.abc.comment;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.example.abc.comment.dto.edit.CommentEditRequestDTO;
import com.example.abc.comment.dto.find.CommentFindAllRequestDTO;
import com.example.abc.comment.dto.find.CommentFindResponseDTO;
import com.example.abc.comment.dto.write.CommentWriteResponseDTO;
import com.example.abc.comment.dto.write.CommentWriteRequestDTO;
import com.example.abc.comment.service.CommentService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/comment")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/write")
    public CommentWriteResponseDTO write(@RequestBody CommentWriteRequestDTO request) {
        return this.commentService.write(request);
    }

    @GetMapping("/find/{commentSeq}")
    public CommentFindResponseDTO find(@PathVariable int commentSeq) {
        return this.commentService.find(commentSeq);
    }

    @GetMapping("/findall/{postSeq}/{page}")
    public List<CommentFindResponseDTO> findAll(
            @PathVariable Integer postSeq,
            @PathVariable Integer page) {

        CommentFindAllRequestDTO requestDTO = new CommentFindAllRequestDTO();
        requestDTO.setPostSeq(postSeq);
        requestDTO.setPage(page == null || page < 1 ? 1 : page);
        requestDTO.setSize(10);

        return this.commentService.findAll(requestDTO);
    }

    @PutMapping("/edit/{commentSeq}")
    public String putEdit(
            @PathVariable Integer commentSeq,
            @RequestBody CommentEditRequestDTO dto) {

        if (commentSeq == null || commentSeq < 1) return "no edit commentSeq";
        return this.commentService.edit(dto) ? "Success" : "fail";
    }

    @DeleteMapping("/remove/{commentSeq}")
    public String remove(
            @PathVariable Integer commentSeq,
            @RequestBody CommentEditRequestDTO dto) {

        if (commentSeq == null || commentSeq < 1) return "no remove commentSeq";
        return this.commentService.remove(dto) ? "Success" : "fail";
    }
}