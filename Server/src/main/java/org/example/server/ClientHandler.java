package org.example.server;

import org.example.Message;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.SocketException;

public class ClientHandler extends Thread {

    final Socket socket;
    ObjectOutputStream oos;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    // synchronized - two threads cannot forward a message at the exact same time
    synchronized void forward(Message message) {
        try {
            oos.writeUnshared(message);
            oos.reset();
            oos.flush();
        } catch (IOException e) {
            System.out.println("Could not forward to client: " + e.getMessage());
        }
    }

    @Override
    public void run() {

        Message message;
        int clientId = 0;

        try {
            oos = new ObjectOutputStream(socket.getOutputStream());
            oos.flush();
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());

            // synchronized - stops threads from forwarding to the client until the id has been written
            synchronized (this) {
                clientId = Server.assignClientId(this);
                oos.writeInt(clientId);
                oos.flush();
            }

            System.out.println("New client connected with ID: " + clientId);

            while (true) {
                message = (Message) ois.readObject();
                message.setSenderId(clientId);
                message.setMessageId(Server.nextMessageId());

                System.out.println("Message received from " + clientId + ": " + message.getPayload());

                if (message.getPayload().equalsIgnoreCase("exit")) {
                    System.out.println("Connection closed with client " + clientId);
                    break;
                }

                Message.logToJson(message);
                Server.route(message);
            }
        } catch (EOFException | SocketException e) {
            System.out.println("Client " + clientId + " disconnected");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            if (clientId != 0) Server.removeClient(clientId);
        }

        // closing resources
        try {
            this.socket.close();
        } catch(IOException e) {
            throw new RuntimeException(e);
        }
    }
}
