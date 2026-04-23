const PostLoadAPI = {
    async getDetail(postSeq) {
        const res = await fetch('/post/data/find/' + postSeq);
        if (!res.ok) throw new Error("Post not found");
        return await res.json();
    },

    renderDetail(post) {
        document.getElementById("display_postSeq").innerText = post.postSeq;
        document.getElementById("display_email").innerText = post.email;
        document.getElementById("display_title").innerText = post.title;
        document.getElementById("display_content").innerText = post.content;
        document.getElementById("display_date").innerText = post.insertDt;
    }
};