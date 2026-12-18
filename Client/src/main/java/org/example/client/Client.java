package org.example.client;

import org.example.Message;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.time.Instant;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws IOException {

        //get the localhost IP address
        InetAddress host = InetAddress.getLocalHost();
        Scanner scanner = new Scanner(System.in);

        try (Socket socket = new Socket(host.getHostName(), 8080)) {

            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            oos.flush();
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());

            int clientId = ois.readInt();
            Thread reader = showReceivedMessage(ois, socket);
            reader.start();

            System.out.println("Connected as client " + clientId);

            Message message = Message.setDefaultMessage();
            message.setSenderId(clientId);

            do {
                System.out.print("Enter receiver id (or 0 for broadcast): ");
                message.setReceiverId(Integer.parseInt(scanner.nextLine()));
                System.out.print("Enter a message (or 'exit'): ");
                message.setPayload(scanner.nextLine());
                message.setTimestamp(Instant.now().toString());

                oos.writeUnshared(message);
                oos.flush();
            } while(!"exit".equalsIgnoreCase(message.getPayload()));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static Thread showReceivedMessage(ObjectInputStream ois, Socket socket) {
        Thread reader = new Thread(() -> {
            try {
                while (true) {
                    Message receivedMessage = (Message) ois.readObject();
                    System.out.println("\nMessage from client " + receivedMessage.getSenderId() + ": " + receivedMessage.getPayload());
                }
            } catch (IOException | ClassNotFoundException e) {
                if (!socket.isClosed()) e.printStackTrace();
            }
        });
        reader.setDaemon(true);
        return reader;
    }
}
