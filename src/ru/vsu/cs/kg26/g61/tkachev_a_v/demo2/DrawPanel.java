package ru.vsu.cs.kg26.g61.tkachev_a_v.demo2;

import ru.vsu.cs.kg26.g61.tkachev_a_v.demo2.picture.World;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DrawPanel extends JPanel implements ActionListener {
    private final World w;
    private final Timer timer;

    public DrawPanel() {
        w = new World();
        setPreferredSize(new Dimension(900, 600));
        timer = new Timer(30, this);
        timer.start();
    }


    @Override
    protected void paintComponent(Graphics gr) {
        super.paintComponent(gr);
        Graphics2D g = (Graphics2D) gr;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        w.draw(g, getWidth(), getHeight());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        w.update();
        repaint();
    }
}