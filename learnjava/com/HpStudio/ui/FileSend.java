package com.HpStudio.ui;

import java.io.BufferedInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.net.Socket;

public class FileSend {
    public static void main(String[] args) throws IOException {
        String host = args.length > 0 ? args[0] : "127.0.0.1";
        int port = args.length > 1 ? Integer.parseInt(args[1]) : 10086;
        String inputPath = args.length > 2 ? args[2] : "D:/CODE/learnjava/com/HpStudio/ui/OnlineSnakeServer.java";
        Path source = Paths.get(inputPath);
        String fileName = source.getFileName().toString();

        try (Socket socket = new Socket(host, port);
             BufferedInputStream bis = new BufferedInputStream(new FileInputStream(inputPath));
             DataOutputStream dos = new DataOutputStream(socket.getOutputStream())) {

            System.out.println("Connected to receiver: " + host + ":" + port);
            System.out.println("Sending file: " + inputPath);
            System.out.println("File name: " + fileName);

            // Protocol: UTF file name + long file size + raw bytes
            long fileSize = source.toFile().length();
            dos.writeUTF(fileName);
            dos.writeLong(fileSize);

            byte[] buf = new byte[8192];
            int len;
            long total = 0;
            while ((len = bis.read(buf)) != -1) {
                dos.write(buf, 0, len);
                total += len;
            }
            dos.flush();
            socket.shutdownOutput();

            System.out.println("Send completed (" + total + " bytes)");
        }
    }
}
