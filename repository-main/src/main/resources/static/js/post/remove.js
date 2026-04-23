const PostRemoveAPI = {
    async removePost(postSeq, email) {
        if (!confirm("Remove this post?")) return;

        const delRes = await fetch('/post/data/remove/' + postSeq, { 
            method: 'DELETE',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ postSeq, email })
        });
        
        if (await delRes.text() === "Success") {
            alert("Removed");
            location.href = "/post/findall";
        } else {
            alert("Remove failed");
        }
    }
};