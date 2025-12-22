const express = require("express");
const http = require("http");
const { Server } = require("socket.io");
const path = require("path");

const app = express();
const server = http.createServer(app);
const io = new Server(server); // socket.io // WebSocket server named as io

// serve client
app.use(express.static(path.join(__dirname, "../client")));

io.on("connection", (socket) => {
    // connection with socket is established
    console.log("🔥 User connected:", socket.id);

    // store username after user sends it
    socket.on("setUsername", (username) => {
        socket.username = username;
    });

    // chat message
    // server is receiving message here
    socket.on("chatMessage", (text) => {
        // server sends that message to everyone
        io.emit("chatMessage", {
            text: text,
            username: socket.username,
            time: new Date().toISOString(),
        });
    });
});

server.listen(3000, () => {
    console.log("🚀 Server running on port 3000");
});
