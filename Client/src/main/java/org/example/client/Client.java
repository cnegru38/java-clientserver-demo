package org.example.client;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws IOException {

        //get the localhost IP address
        InetAddress host = InetAddress.getLocalHost();
        Scanner scanner = new Scanner(System.in);

        try (Socket socket = new Socket(host.getHostName(), 8080);
             ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream())) {
            while (true) {
                System.out.print("Enter a message (or 'exit'): ");
                String message = scanner.nextLine();

                oos.writeObject(message);
                oos.flush();

                if (message.equalsIgnoreCase("exit")) break;
            }
        }
    }
}
