const CommentRemoveAPI = {
    async remove(commentSeq) {
        const email = document.getElementById("currentUserEmail").value;
        const res = await fetch(`/comment/remove/${commentSeq}`, {
            method: "DELETE",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ commentSeq, email })
        });
        return await res.text();
    }
};

async function handleDeleteComment(cSeq) {
    if (!confirm("Delete this comment?")) return;
    const result = await CommentRemoveAPI.remove(cSeq);
    if (result.trim() === "Success") {
        await displayComments(currentCommentPage);
    } else {
        alert("Delete failed : " + result);
    }
}