const CommentWriteAPI = {
    async write(postSeq, email, content) {
        const res = await fetch('/comment/write', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ postSeq, email, content })
        });
        return await res.json();
    }
};