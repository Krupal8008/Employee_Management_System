package ems;
import java.util.Scanner;
import javax.swing.*;
import java.awt.*;
import java.awt.Color;
import java.awt.event.*;

public class Loading_data extends JFrame{
    
    JProgressBar jp;

    public Loading_data() {
        JLabel jl = new JLabel("Loading....?");
        jl.setBounds(185, 80, 100, 20);
        add(jl);
        jp = new JProgressBar();
        jp.setBounds(155, 105, 120, 20);
        jp.setStringPainted(true);
        jp.setValue(0);
        add(jp);
        setLocation(650, 300);
        getContentPane().setBackground(Color.decode("#ffe9ec"));
        setSize(500, 350);
        setLayout(null);
        setVisible(true);
        fill();
//        JProgressBar jp=new JProgressBar();
//        jp.set
    }
    public static void main(String[] args) {
        Loading_data l1 = new Loading_data();
    }

    public void fill() {
        Thread t = new Thread(() -> {
            try {
                for (int i = 0; i <= 100; i++) {
                    final int value = i;
                    SwingUtilities.invokeLater(() -> jp.setValue(value));
                    Thread.sleep(10);
                }

                Dashboard secondWindow = new Dashboard();
                secondWindow.setVisible(true);

                // Optional: Hide the current window
                this.dispose();

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        t.start();

    }
    
}
