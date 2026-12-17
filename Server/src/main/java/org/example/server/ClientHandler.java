package org.example.server;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.Socket;

public class ClientHandler extends Thread {
    final Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        String message;

        try {

            //read from socket to ObjectInputStream object
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());

            while (true) {
                message = (String) ois.readObject();
                System.out.println("Message Received: " + message);

                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("Connection closed: socket: " + socket);
                    break;
                }
            }
        } catch (EOFException e) {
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
