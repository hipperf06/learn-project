package com.HpStudio.ui;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.net.ServerSocket;
import java.net.Socket;

public class server {
    public static void main(String[] args) throws IOException {
        try (ServerSocket server = new ServerSocket(10086)) {
            System.out.println("HTTP server listening at http://127.0.0.1:10086");

            while (true) {
                try (Socket socket = server.accept();
                     BufferedReader reader = new BufferedReader(
                             new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
                     OutputStream out = socket.getOutputStream()) {

                    String requestLine = reader.readLine();
                    if (requestLine == null || requestLine.isEmpty()) {
                        continue;
                    }
                    System.out.println("Request: " + requestLine);

                    String line;
                    while ((line = reader.readLine()) != null && !line.isEmpty()) {
                        // Skip HTTP headers.
                    }

                    String body = "Hello from Java HTTP server";
                    byte[] bodyBytes = body.getBytes(StandardCharsets.UTF_8);
                    String headers = "HTTP/1.1 200 OK\r\n"
                            + "Content-Type: text/plain; charset=UTF-8\r\n"
                            + "Content-Length: " + bodyBytes.length + "\r\n"
                            + "Connection: close\r\n"
                            + "\r\n";
                    out.write(headers.getBytes(StandardCharsets.UTF_8));
                    out.write(bodyBytes);
                    out.flush();
                } catch (IOException e) {
                    System.out.println("Request failed: " + e.getMessage());
                }
            }
        }
    }
}
