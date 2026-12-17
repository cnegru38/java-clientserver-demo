package org.example.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    private final ServerSocket serverSocket;
    private final ServerProperties props;

    public Server(ServerProperties props) throws IOException {
        this.props = props;
        this.serverSocket = new ServerSocket(props.port());
    }

    public static void main(String[] args) throws IOException {

        Server server = new Server(ServerProperties.defaults());

        //keep listening indefinitely until program is terminated
        while (true) {
            System.out.println("Waiting for the client request");

            //creating socket. this socket will keep waiting for client connection
            Socket socket;

            try {
                socket = server.serverSocket.accept();
                System.out.println("New socket connected: " + socket);

            Thread t = new ClientHandler(socket);
            t.start();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
