
const BASE_URL = "http://localhost:8080";

/* ================= REGISTER ================= */
function registerUser() {

    const user = {
        username: document.getElementById("username").value,
        email: document.getElementById("email").value,
        password: document.getElementById("password").value
    };

    fetch(`${BASE_URL}/api/users/register`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(user)
    })
    .then(res => {
        if (!res.ok) throw new Error("Registration failed");
        return res.text();
    })
    .then(() => {
        alert("Registration Successful");
        window.location.href = "login.html";
    })
    .catch(err => alert(err.message));
}


/* ================= LOGIN ================= */
function loginUser() {

    const user = {
        email: document.getElementById("email").value,
        password: document.getElementById("password").value
    };

    fetch(`${BASE_URL}/api/users/login`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(user)
    })
    .then(res => {
        if (!res.ok) throw new Error("Login failed");
        return res.json();
    })
    .then(data => {
        localStorage.setItem("user", JSON.stringify(data));
        alert("Login Successful");
        window.location.href = "index.html";
    })
    .catch(err => alert(err.message));
}


/* ================= CREATE POST ================= */
function createPost() {

    const user = JSON.parse(localStorage.getItem("user"));

    if (!user) {
        alert("Please login first");
        window.location.href = "login.html";
        return;
    }

    const post = {
        title: document.getElementById("title").value,
        content: document.getElementById("content").value,
        userId: user.id
    };

fetch(`${BASE_URL}/api/comments/${postId}/${userId}`, {
	        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(post)
    })
    .then(res => {
        if (!res.ok) throw new Error("Post creation failed");
        return res.json();
    })
    .then(() => {
        alert("Post Created Successfully");
        window.location.href = "index.html";
    })
    .catch(err => alert(err.message));
}

/* ================= LOAD POSTS ================= */
function loadPosts() {

    fetch(`${BASE_URL}/api/posts`)
    .then(res => {
        if (!res.ok) throw new Error("Failed to load posts");
        return res.json();
    })
    .then(posts => {

        let html = "";

        posts.forEach(post => {
            html += `
                <div class="card p-3 mb-3 shadow">
                    <h4>${post.title}</h4>
                    <p>${post.content}</p>
                </div>
            `;
        });

        document.getElementById("postContainer").innerHTML = html;
    })
    .catch(err => console.log(err));
}


/* ================= ADD COMMENT ================= */
function addComment(postId) {

    const user = JSON.parse(localStorage.getItem("user"));

    const comment = {
        postId: postId,
        userId: user ? user.id : null,
        text: document.getElementById("c" + postId)?.value
    };

    fetch(`${BASE_URL}/api/comments`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(comment)
    })
    .then(res => {
        if (!res.ok) throw new Error("Comment failed");
        return res.json();
    })
    .then(() => {
        alert("Comment Added");
    })
    .catch(err => alert(err.message));
}


/* ================= LOGOUT ================= */
function logout() {
    localStorage.removeItem("user");
    window.location.href = "login.html";
}


/* ================= AUTO LOAD POSTS ================= */
if (window.location.pathname.includes("index.html")) {
    loadPosts();
}