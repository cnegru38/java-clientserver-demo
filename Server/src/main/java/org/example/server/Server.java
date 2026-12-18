package org.example.server;

import org.example.Message;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import static org.example.MessageType.BROADCAST;
import static org.example.MessageType.UNICAST;

public class Server {

    private final ServerSocket serverSocket;
    private final ServerProperties props;

    public Server(ServerProperties props) throws IOException {
        this.props = props;
        this.serverSocket = new ServerSocket(props.port());
    }

    private static final Map<Integer, ClientHandler> clients = new ConcurrentHashMap<>();
    private static int lastClientId = 0;
    private static final AtomicInteger lastMessageId = new AtomicInteger(0);

    // synchronized - only one thread should be able to assign a client id at a time
    static synchronized int assignClientId(ClientHandler handler) {
        int id;
        do {
            id = ++lastClientId;
        } while (clients.containsKey(id));   // skip ids already in use
        clients.put(id, handler);
        return id;
    }

    static void removeClientId(int id) {
        clients.remove(id);
    }

    static int nextMessageId() {
        return lastMessageId.incrementAndGet();
    }

    static void route(Message message) {
        int receiverId = message.getReceiverId();

        if (receiverId == 0) {
            message.setType(BROADCAST);
            clients.forEach((id, handler) -> {
                if (id != message.getSenderId()) handler.forward(message);   // everyone except the sender
            });
        } else {
            message.setType(UNICAST);
            ClientHandler target = clients.get(receiverId);
            if (target != null) {
                target.forward(message);
            } else {
                System.out.println("No client with id " + receiverId);
            }
        }
    }

    public static void main(String[] args) throws IOException {

        Server server = new Server(ServerProperties.defaults());
        System.out.println("Waiting for client requests.");

        //keep listening indefinitely until program is terminated
        while (true) {

            //creating socket. this socket will keep waiting for client connection
            Socket socket;

            try {
                socket = server.serverSocket.accept();

            Thread t = new ClientHandler(socket);
            t.start();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
