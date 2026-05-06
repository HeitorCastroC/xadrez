package com.example;



public class piece {
    public int currentColuna;
    public int currentLinha;
    

    public int getCurrentColuna(){
        return currentColuna;
    }
    public int getCurrentLinha(){
        return currentLinha;
    }
    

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


