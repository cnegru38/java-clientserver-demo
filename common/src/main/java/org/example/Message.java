package org.example;

import java.io.IOException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.io.File;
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

    public MessageType getType() {
        return type;
    }

    public int getMessageId() {
        return messageId;
    }

    public int getSenderId() {
        return senderId;
    }

    public int getReceiverId() {
        return receiverId;
    }

    public String getTimestamp() {
        return timestamp;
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

    public static synchronized void logToJson(Message message) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode jsonNode = mapper.createObjectNode();
        File log_file = new File("common/src/main/resources/log.json");

        ArrayNode log = log_file.exists() && log_file.length() > 0
                ? (ArrayNode) mapper.readTree(log_file)
                : mapper.createArrayNode();

        jsonNode.put("message_type", message.getType().toString());
        jsonNode.put("message_id", message.getMessageId());
        jsonNode.put("sender_id", message.getSenderId());
        jsonNode.put("receiver_id", message.getReceiverId());
        jsonNode.put("timestamp", message.getTimestamp());
        jsonNode.put("payload", message.getPayload());

        log.add(jsonNode);
        mapper.writerWithDefaultPrettyPrinter().writeValue(log_file, log);
    }
}
