package com.example;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UdpServer {
    private final int port;
    private final ExecutorService workers = Executors.newCachedThreadPool();

    public UdpServer(int port) {
        this.port = port;
    }

    public void start() {
        try (DatagramSocket socket = new DatagramSocket(port)) {
            byte[] buffer = new byte[1024];
            while (!workers.isShutdown()) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);
                workers.submit(() -> respond(socket, packet));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void respond(DatagramSocket socket, DatagramPacket packet) {
        String payload = new String(packet.getData(), packet.getOffset(), packet.getLength(), StandardCharsets.UTF_8);
        byte[] reply = ("echo: " + payload).getBytes(StandardCharsets.UTF_8);
        DatagramPacket response = new DatagramPacket(reply, reply.length, packet.getAddress(), packet.getPort());
        try {
            socket.send(response);
        } catch (IOException ignored) {
        }
    }
}
