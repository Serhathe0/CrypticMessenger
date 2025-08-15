# 🔒 CrypticMessenger

**CrypticMessenger** is a secure real-time messaging application built with Java (backend) and WebSocket technology, featuring **AES encryption** for privacy.  
Messages are encrypted before sending and decrypted only on the recipient's side, ensuring **true end-to-end security**.

---

## 🚀 Features
- 🔑 **AES encryption** for secure communication
- ⚡ **Real-time messaging** using WebSocket
- 🛡 **End-to-end security** (server never sees plain text)
- ⏱ **Self-destructing messages** after 5 minutes
- 💻 Simple and lightweight architecture

---

## 📂 Project Structure
/src
├── backend
│ ├── WebSocket server
│ ├── AES encryption/decryption
│ └── Message handling
└── frontend
├── WebSocket client
├── Message encrypt/decrypt
└── UI display

---

## 🛠 Installation & Setup

### 
1️⃣ Clone the repository
```bash
git clone https://github.com/YOUR_USERNAME/SecureChat.git
cd SecureChat
2️⃣ Backend setup (Java)

Open the project in your IDE (IntelliJ / Eclipse)

Configure your AES key in the backend

Run the WebSocket server

3️⃣ Frontend setup

Open index.html in your browser

Connect to the WebSocket server

Start sending encrypted messages

messages

📌 Usage

Type your message in the input box

Message is encrypted before leaving your device

Recipient decrypts the message on their side

Message self-destructs after 5 minutes

📜 License

This project is licensed under the MIT License – feel free to use and modify.

👨‍💻 Author

Developed by Ali Serhat Aslan
📧 Contact: serhathe0@gmail.com