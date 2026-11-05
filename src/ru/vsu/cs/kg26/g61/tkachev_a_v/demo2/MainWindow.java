package ru.vsu.cs.kg26.g61.tkachev_a_v.demo2;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {
    public MainWindow() {
        setTitle("Дом остался, крыша уехала");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);
        setContentPane(new DrawPanel());
        pack();
        setMinimumSize(new Dimension(600, 400));
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}