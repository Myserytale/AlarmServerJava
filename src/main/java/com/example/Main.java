package com.example;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        TcpServer tcpServer = new TcpServer(5000);
        UdpServer udpServer = new UdpServer(5001);

        Thread tcpThread = new Thread(tcpServer::start, "tcp-server");
        Thread udpThread = new Thread(udpServer::start, "udp-server");

        tcpThread.start();
        udpThread.start();
    }
}
