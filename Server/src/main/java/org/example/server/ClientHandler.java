package org.example.server;

import org.example.client.Message;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.SocketException;

public class ClientHandler extends Thread {
    final Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        Message message = Message.setDefaultMessage();

        try {
            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            oos.flush();
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());

            while (true) {
                message = (Message) ois.readObject();
                System.out.println("Message Received: " + message.getPayload());

                if (message.getPayload().equalsIgnoreCase("exit")) {
                    System.out.println("Connection closed: socket: " + socket);
                    break;
                }
            }
        } catch (EOFException | SocketException e) {
            System.out.println("Client disconnected");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        // closing resources
        try {
            this.socket.close();
        } catch(IOException e) {
            throw new RuntimeException(e);
        }
    }
}
