const CommentEditAPI = {
    async update(commentSeq, content) {
        const email = document.getElementById("currentUserEmail").value;
        const res = await fetch(`/comment/edit/${commentSeq}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ commentSeq, email, content })
        });
        return await res.text();
    }
};

function openEditComment(cSeq) {
    const textSpan = document.getElementById(`comment_text_${cSeq}`);
    const originalText = textSpan.innerText;
    const btnArea = document.getElementById(`comment_btns_${cSeq}`);

    textSpan.innerHTML = `<input type="text" id="edit_input_${cSeq}" value="${originalText}" style="width:70%">`;

    btnArea.innerHTML = `
        <button type="button" onclick="submitEditComment(${cSeq})">Save</button>
        <button type="button" onclick="displayComments(currentCommentPage)">Cancel</button>
    `;
}

async function submitEditComment(cSeq) {
    const input = document.getElementById(`edit_input_${cSeq}`);
    const newContent = input.value;

    if (!newContent.trim()) return alert("Content is empty");

    const result = await CommentEditAPI.update(cSeq, newContent);
    if (result.trim() === "Success") {
        await displayComments(currentCommentPage);
    } else {
        alert("Edit failed : " + result);
        await displayComments(currentCommentPage);
    }
}