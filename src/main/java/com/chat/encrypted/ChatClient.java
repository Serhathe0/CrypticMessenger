package com.chat.encrypted;

import javax.websocket.*;
import java.net.URI;
import java.util.Scanner;

@ClientEndpoint
public class ChatClient {

    private Session session;

    @OnOpen
    public void onOpen(Session session) {
        this.session = session;
        System.out.println("Bağlandı: " + session.getId());

        // Mesaj gönderme thread’i
        new Thread(() -> {
            Scanner sc = new Scanner(System.in);
            while (true) {
                System.out.print("Mesaj: ");
                String msg = sc.nextLine();
                try {
                    String encryptedMsg = AESUtil.encrypt(msg);
                    session.getBasicRemote().sendText(encryptedMsg);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            
        }).start();
    }

    @OnMessage
    public void onMessage(String message) {
        try {
            String decrypted = AESUtil.decrypt(message);
            System.out.println("Gelen (çözüldü): " + decrypted);
        } catch (Exception e) {
            System.out.println("Gelen (çözülemedi): " + message);
        }
    }

    public static void main(String[] args) throws Exception {
        WebSocketContainer container = ContainerProvider.getWebSocketContainer();
        container.connectToServer(ChatClient.class, new URI("ws://localhost:8080/ws/chat"));
    }
}
