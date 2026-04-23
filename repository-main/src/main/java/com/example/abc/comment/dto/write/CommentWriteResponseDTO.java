package com.example.abc.comment.dto.write;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CommentWriteResponseDTO { // DBに実際に貯蔵された項目、commentSeqはmapperが勝手に追加したものクライアントの操作なし、出入るパッケージ
    private int commentSeq; // Mapperで追加
    private int postSeq;
    private String content;
    private String email;
    

    @Builder
    public CommentWriteResponseDTO(int commentSeq, int postSeq, String email, String content) {
        this.commentSeq = commentSeq;
        this.postSeq = postSeq;
        this.email = email;
        this.content = content;
    }
}