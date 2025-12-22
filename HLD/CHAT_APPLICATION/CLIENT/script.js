const username = prompt("Enter your name:");
// socket.emit("setUsername", username);
document.getElementById("usernameDisplay").textContent = username;

const messagesEl = document.getElementById("messages");
const form = document.getElementById("messageForm");
const input = document.getElementById("messageInput");

// Send message
form.addEventListener("submit", (e) => {
    e.preventDefault();
    const text = input.value.trim(); // How are you.
    if (!text) return;

    socket.emit("chatMessage", text);
    input.value = "";
    input.focus();
});
