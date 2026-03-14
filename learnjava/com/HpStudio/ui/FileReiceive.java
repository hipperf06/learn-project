package com.HpStudio.ui;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.net.ServerSocket;
import java.net.Socket;

public class FileReiceive {
    public static void main(String[] args) throws IOException {
        int port = 10086;
        Path outputDir = Paths.get("D:/CODE/learnjava/received");

        try (ServerSocket serverSocket = new ServerSocket(port);
             Socket socket = serverSocket.accept();
             DataInputStream dis = new DataInputStream(new BufferedInputStream(socket.getInputStream()))) {

            System.out.println("Receiver listening on port " + port);
            System.out.println("Client connected: " + socket.getInetAddress().getHostAddress() + ":" + socket.getPort());

            String fileName = dis.readUTF();
            long expectedSize = dis.readLong();
            Files.createDirectories(outputDir);
            Path outputPath = outputDir.resolve(fileName);

            try (BufferedOutputStream bos = new BufferedOutputStream(Files.newOutputStream(
                    outputPath, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING))) {
                byte[] buf = new byte[8192];
                int len;
                long total = 0;
                while ((len = dis.read(buf)) != -1) {
                    bos.write(buf, 0, len);
                    total += len;
                }
                bos.flush();

                System.out.println("File received: " + outputPath.toAbsolutePath());
                System.out.println("Size: " + total + " bytes (expected " + expectedSize + " bytes)");
            }
        }
    }
}
