const CommentLoadAPI = {
    async findAll(postSeq, page = 1) {
        const res = await fetch(`/comment/findall/${postSeq}/${page}`);
        if (!res.ok) return [];
        return await res.json();
    },

    async renderList(postSeq, page = 1) {
        const comments = await this.findAll(postSeq, page);
        const listArea = document.getElementById("comment_list");
        listArea.innerHTML = "";

        if (!Array.isArray(comments) || comments.length === 0) {
            listArea.innerHTML = "<p>No comments yet.</p>";
            this.renderPagination(postSeq, page, 0);
            return;
        }

        let html = "";
        comments.forEach(c => {
            html += `
                <div id="comment_unit_${c.commentSeq}" style="border-bottom: 1px solid #eee; padding: 10px;">
                    <div>
                        <strong>${c.email}</strong>
                    </div>
                    <div>
                        <span id="comment_text_${c.commentSeq}">${c.content}</span>
                    </div>
                    <div id="comment_btns_${c.commentSeq}" style="margin-top: 5px;">
                        <button type="button" onclick="openEditComment(${c.commentSeq})">Edit</button>
                        <button type="button" onclick="handleDeleteComment(${c.commentSeq})">Delete</button>
                    </div>
                </div>`;
        });
        listArea.innerHTML = html;
        this.renderPagination(postSeq, page, comments.length);
    },

    renderPagination(postSeq, currentPage, count) {
        const area = document.getElementById("comment_pagination");
        if (!area) return;
        let html = "";
        if (currentPage > 1)
            html += `<button type="button" onclick="displayComments(${currentPage - 1})">Prev</button>`;
        html += `<span> Page ${currentPage} </span>`;
        if (count === 10)
            html += `<button type="button" onclick="displayComments(${currentPage + 1})">Next</button>`;
        area.innerHTML = html;
    }
};