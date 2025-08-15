package com.chat.encrypted;

import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.*;
import java.util.concurrent.*;

public class ChatWebSocketHandler extends TextWebSocketHandler {

    private static final List<WebSocketSession> sessions = new CopyOnWriteArrayList<>();

    // Mesajları RAM’de saklayacağımız basit bir key-value yapısı
    private static final Map<String, String> messageStore = new ConcurrentHashMap<>();

    // 5 dakika sonra mesajları silmek için zamanlayıcı
    private static final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        sessions.add(session);
        System.out.println("Yeni bağlantı: " + session.getId());
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        sessions.remove(session);
        System.out.println("Bağlantı kapandı: " + session.getId());
    }

    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage message) {
        try {
            String plainText = message.getPayload();
            System.out.println("Gelen mesaj: " + plainText);

            // AES ile şifrele
            String encryptedMessage = CryptoUtil.encrypt(plainText);
            System.out.println("Şifreli mesaj: " + encryptedMessage);

            // Mesajı RAM’de sakla (benzersiz bir ID ile)
            String messageId = UUID.randomUUID().toString();
            messageStore.put(messageId, encryptedMessage);

            // Bağlı herkese şifreli mesajı gönder
            for (WebSocketSession s : sessions) {
                s.sendMessage(new TextMessage(encryptedMessage));
            }

            // 5 dakika sonra mesajı RAM’den sil
            scheduler.schedule(() -> {
                messageStore.remove(messageId);
                System.out.println("Mesaj silindi: " + messageId);
            }, 5, TimeUnit.MINUTES);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
