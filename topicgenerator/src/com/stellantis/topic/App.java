package com.stellantis.topic;

import java.awt.Toolkit;

import javax.swing.JFrame;

public class App {
    public static void main(String[] args) {
        TopicFrame frame = new TopicFrame();
        frame.setTitle("Topic Generator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(Toolkit.getDefaultToolkit().getScreenSize());
        frame.setVisible(true);
    }
}
