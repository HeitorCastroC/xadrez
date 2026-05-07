package com.example.pecas;



public abstract class piece {
    public int currentColuna;
    public int currentLinha;
    
    public String getNome(){
        return null;
    }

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

    public void move(piece[][] tabuleiro){
        
        int newLinha = currentLinha + 1;

        if (newLinha < tabuleiro.length) {
            currentLinha = newLinha;
        }
        else{ }

    }

   

}


