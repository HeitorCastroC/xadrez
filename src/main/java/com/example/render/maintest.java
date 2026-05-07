package com.example.render;

import javax.swing.JFrame;

public class maintest {
    public static void main(String[] args){
        JFrame frame = new JFrame("render");
        frame.setSize(800, 800);
        
        render render = new render();
        frame.add(render);
        frame.setVisible(true);

    }
    
}
