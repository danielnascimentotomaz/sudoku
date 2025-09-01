package org.example.ui.custom.frame;

import org.example.ui.custom.panel.MainPanel;

import javax.swing.*;
import java.awt.*;


public class MainFrame extends JFrame {

    public MainFrame(final Dimension dimension, final MainPanel mainPanel){
        this.setTitle("Sudoku");
        this.setSize(dimension);
        this.setPreferredSize(dimension);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setVisible(true);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.add(mainPanel);

    }


}
