package com.example;


public class cavalo extends piece{

    String nome = "H";

    @Override
    public String getNome(){
        return nome;
    }

    public cavalo(int currentColuna, int currentLinha) {
        super(currentColuna, currentLinha);
    }

    @Override
    public void move(piece[][] tabuleiro){

        int newLinha = currentLinha + 3;
        int newColuna = currentColuna + 1;

        if (newLinha < tabuleiro.length && newColuna < tabuleiro.length) {
            currentLinha = newLinha;
            currentColuna = newColuna;
        }
        else{ }
    }

    
}
