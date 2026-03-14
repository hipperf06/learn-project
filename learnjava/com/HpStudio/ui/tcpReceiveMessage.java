package com.HpStudio.ui;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class tcpReceiveMessage {
    public static void main(String[] args) throws IOException {
      Socket socket = new Socket("127.0.0.1",10086);
      InputStream inputStream = socket.getInputStream();
      OutputStream outputStream = socket.getOutputStream();
      outputStream.write("hello".getBytes());
      outputStream.close();
      socket.close();
    }
}
