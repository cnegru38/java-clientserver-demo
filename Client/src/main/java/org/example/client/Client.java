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
            Message message = Message.setDefaultMessage();

            do {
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
}
