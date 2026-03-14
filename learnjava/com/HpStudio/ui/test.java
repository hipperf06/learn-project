package com.HpStudio.ui;
import javax.swing.*;
import java.awt.*;

public class test {
    public static void main(String[] args) {
        JFrame gameframe = new JFrame();
        gameframe.setSize(603,680);
        gameframe.setVisible(true);
        JFrame  loginframe = new JFrame();
        loginframe.setSize(603,680);
        loginframe.setVisible(true);
        JFrame  registerframe = new JFrame();
        registerframe.setSize(603,680);
        registerframe.setVisible(true);
        JFrame frame = new JFrame("自适应示例");

        // 获取屏幕尺寸
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int screenW = screen.width;
        int screenH = screen.height;

        // 按屏幕 80% 设置窗口大小
        int w = (int) (screenW * 0.8);
        int h = (int) (screenH * 0.8);
        frame.setSize(w, h);

        // 居中显示
        frame.setLocationRelativeTo(null);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

}
