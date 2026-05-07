package com.example;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

public class render extends JPanel {
    
    @Override
    public void paintChildren(Graphics g){
        super.paintChildren(g);
        Graphics2D g2 = (Graphics2D)g;

        int casa = 600/8;
        

        for (int i = 0; i < 8; i++){
            for (int j = 0; j < 8; j++){
                if ((i + j) % 2 == 0) {  
                    g2.setColor(Color.white);
                } else {
                    g2.setColor(Color.black);
                }
                g2.fillRect(i * casa, j * casa, casa, casa);
                

        }

        



    }

}
}