package com.example.abc.post;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.abc.post.dto.edit.PostEditRequestDTO;
import com.example.abc.post.dto.find.PostFindAllRequestDTO;
import com.example.abc.post.dto.find.PostFindResponseDTO;
import com.example.abc.post.dto.write.PostWriteRequestDTO;
import com.example.abc.post.dto.write.PostWriteResponseDTO;
import com.example.abc.post.service.PostService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/post")
class PostViewController {
    @GetMapping("/write")
    public String getWrite() {
        return "post/write"; 
    }

    @GetMapping({"/find", "/find/{postSeq}"})
    public String getPost() {
        return "post/find"; 
    }

    @GetMapping({"/findall", "/findall/{page}"})
    public String getFindAllView() {
        return "post/findall"; 
    }

    @GetMapping({"/edit", "/edit/{postSeq}"})
    public String getEdit(@PathVariable("postSeq") Integer postSeq) {
        if(postSeq == null || postSeq < 1) {
            return "post/findall"; // error
        }
        return "post/edit";
    }
}

@RestController
@RequiredArgsConstructor
@RequestMapping("/post/data")
public class PostController {

    private final PostService postService;

    @PostMapping("/write")
    public PostWriteResponseDTO postWrite(PostWriteRequestDTO request) {

        PostWriteResponseDTO response = this.postService.write(request);

        return response;
    }

    @GetMapping("/find/{postSeq}")
    public PostFindResponseDTO getFind(@PathVariable("postSeq") Integer postSeq) {
        
        if(postSeq == null || postSeq < 1) {
            postSeq = 0; // findall
        }

        PostFindResponseDTO response = this.postService.find(postSeq);

        return response;
    }

    @GetMapping("/findall/{page}")
    @ResponseBody
    public Map<String, Object> getFindAll(@PathVariable("page") Integer page) {
        Map<String, Object> response = new HashMap<>();
        
        PostFindAllRequestDTO requestDTO = new PostFindAllRequestDTO();
        int currentPage = (page == null || page < 1) ? 1 : page;
        requestDTO.setPage(currentPage);
        requestDTO.setSize(10);

        List<PostFindResponseDTO> list = this.postService.findAll(requestDTO);
        int totalCount = this.postService.countAll();

        response.put("list", list);
        response.put("totalCount", totalCount);
        response.put("currentPage", currentPage);
        
        return response;
    }

    @PutMapping("/edit/{postSeq}")
    public String putEdit(@PathVariable("postSeq") Integer postSeq, PostEditRequestDTO request) {
        if(postSeq == null || postSeq < 1) {
            postSeq = 0; // findall
            return "no edit postSeq";
        }

        if (this.postService.edit(request)) {
            return "Success";
        }
        else {
            return "fail";
        }
    }

    @DeleteMapping("/remove/{postSeq}")
    public String remove(@PathVariable("postSeq") Integer postSeq, @RequestBody PostEditRequestDTO request) {
        if(postSeq == null || postSeq < 1) {
            postSeq = 0; // findall
            return "no remove postSeq";
        }
        if (this.postService.remove(request)) {
            return "Success";
        }
        else {
            return "fail";
        }
    }

}
