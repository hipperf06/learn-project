package com.HpStudio.ui;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

public class udpReiceveMessage {
    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket(10086);
        System.out.println("UDP receiver started on port 10086");

        byte[] buffer = new byte[1024];
        while (true) {
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            socket.receive(packet);

            String ip = packet.getAddress().getHostAddress();
            int port = packet.getPort();
            String msg = new String(packet.getData(), 0, packet.getLength(), StandardCharsets.UTF_8);

            System.out.println("from " + ip + ":" + port + " -> " + msg);
            if ("exit".equalsIgnoreCase(msg.trim())) {
                break;
            }
        }

        socket.close();
    }
}
