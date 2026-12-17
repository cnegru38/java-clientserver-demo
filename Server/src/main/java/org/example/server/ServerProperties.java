package org.example.server;

import java.time.Duration;

public record ServerProperties(
        String host,
        int port,
        Duration heartbeatInterval,
        Duration responseTimeout,
        int maxFailedAttempts,
        Duration initialReconnectInterval,
        Duration maxReconnectInterval,
        int maxSockets) {

    public static ServerProperties defaults() {
        return new ServerProperties("localhost", 8080,
                Duration.ofSeconds(5), Duration.ofSeconds(3), 3,
                Duration.ofSeconds(2), Duration.ofSeconds(30), 8);
    }
}
