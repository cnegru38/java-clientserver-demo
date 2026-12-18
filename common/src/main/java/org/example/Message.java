package org.example;

import java.io.Serializable;

import static org.example.MessageType.BROADCAST;

public class Message implements Serializable {

    private MessageType type;
    private int messageId;
    private int senderId;
    private int receiverId;
    private String timestamp;
    private String payload;

    public Message(MessageType type, int messageId, int senderId, int receiverId, String timestamp, String payload) {
        this.type = type;
        this.messageId = messageId;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.timestamp = timestamp;
        this.payload = payload;
    }

    public int getSenderId() {
        return senderId;
    }

    public int getReceiverId() {
        return receiverId;
    }

    public String getPayload() {
        return payload;
    }

    public void setType(MessageType type) {
        this.type = type;
    }

    public void setMessageId(int messageId) {
        this.messageId = messageId;
    }

    public void setSenderId(int senderId) {
        this.senderId = senderId;
    }

    public void setReceiverId(int receiverId) {
        this.receiverId = receiverId;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public static Message setDefaultMessage() {
        return new Message(BROADCAST, 1, 1, 1, null, null);
    }
}
