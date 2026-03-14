package com.HpStudio.ui;

import javax.swing.*;
import java.awt.*;

public class GameJFrame extends JFrame {
    public GameJFrame() {

        extracted1();
        initImage();
        this.setVisible(true);
    }

    private void initImage() {
        ImageIcon icon = new ImageIcon("img/微信图片_20251107191835_115_23.jpg");
        JLabel label = new JLabel(icon);
        label.setBounds(0,0,icon.getIconWidth(),icon.getIconHeight());
        this.add(label);
    }

    private void extracted1() {
        extracted();
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("功能");
        JMenu aboutMenu = new JMenu("About");
        JMenuItem replayItem = new JMenuItem("重新游戏");
        JMenuItem reloginItem=new JMenuItem("重新登陆");
        JMenuItem closeItem=new JMenuItem("关闭游戏");
        JMenuItem aboutItem=new JMenuItem("About");
        menu.add(replayItem);
        menu.add(reloginItem);
        menu.add(closeItem);
        menuBar.add(menu);
        menuBar.add(aboutMenu);
        this.setJMenuBar(menuBar);
    }

    private void extracted() {
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int screenW = screen.width;
        int screenH = screen.height;
        this.setSize((int) (screenW*0.8), (int) (screenH*0.8));
        System.out.println(screenW*0.8+","+screenH*0.8);
        this.setAlwaysOnTop(true);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setTitle("我的小游戏");
        this.setLayout(null);
    }

}
