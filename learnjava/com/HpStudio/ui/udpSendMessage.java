package com.HpStudio.ui;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class udpSendMessage {
    public static void main(String[] args) throws IOException {
        DatagramSocket ds = new DatagramSocket();
        Scanner sc = new Scanner(System.in);

        System.out.print("target ip (default 127.0.0.1): ");
        String inputIp = sc.nextLine().trim();
        String targetIp = inputIp.isEmpty() ? "127.0.0.1" : inputIp;

        InetAddress address = InetAddress.getByName(targetIp);
        int port = 10086;

        System.out.println("type message, 'exit' to quit");
        while (true) {
            String word = sc.nextLine();
            byte[] buf = word.getBytes(StandardCharsets.UTF_8);
            DatagramPacket dp = new DatagramPacket(buf, buf.length, address, port);
            ds.send(dp);

            if ("exit".equalsIgnoreCase(word.trim())) {
                break;
            }
        }

        ds.close();
    }
}
