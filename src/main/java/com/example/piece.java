package com.example;



public class piece {
    public String nome = "x";
    public boolean isWhite;
    public int currentColuna;
    public int currentLinha;
    int[][] finalPosition;

    public int getCurrentColuna(){
        return currentColuna;
    }
    public int getCurrentLinha(){
        return currentLinha;
    }
    public String getNome(){
        return nome;
    }

    public piece(int currentColuna, int currentLinha, String nome) {
        this.currentColuna = currentColuna;
        this.currentLinha  = currentLinha;
        this.nome = nome;
    }

    public void move(String[][] tabuleiro){
        
        int newLinha = currentLinha + 1;

        if (newLinha < tabuleiro.length) {
            currentLinha = newLinha;
        }
        else{ }

    }

   

}


