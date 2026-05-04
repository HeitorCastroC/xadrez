package com.example;

public class piece {
    public boolean isWhite;
    public int currentColuna;
    public int currentLinha;

    public piece(int currentColuna, int currentLinha) {
        this.currentColuna = currentColuna;
        this.currentLinha  = currentLinha;
    }

    public void move(String[][] tabuleiro){
        
        int newLinha = currentLinha + 1;

        if (newLinha < tabuleiro.length) {
            currentLinha = newLinha;
        
        }
        else{ }
    }

}


