package com.stellantis.topic;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class TopicFrame extends JFrame {
    public TopicFrame() {
        JPanel panel = new JPanel();
        TopicPanel topicPanel = new TopicPanel();
        panel.add(topicPanel);
        add(panel, BorderLayout.CENTER);
    }

}
