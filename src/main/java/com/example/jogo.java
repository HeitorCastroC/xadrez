package com.example;

import com.example.tabuleiro;
import com.example.piece;
import java.util.Scanner;

public class jogo {
    public tabuleiro tabuleiro;
    public piece peca;

    public jogo() {
        tabuleiro = new tabuleiro();
        peca = new piece(0, 0, "x");
    }

    public void comecar() {
        tabuleiro.mostrar();
    }

    public void mover(){
        int c = peca.getCurrentColuna();
        int l = peca.getCurrentLinha();
        String nome = peca.getNome();

        int tempC = peca.getCurrentColuna();
        int tempL = peca.getCurrentLinha();
    
        peca.move(tabuleiro.matriz);

        c = peca.getCurrentColuna();
        l = peca.getCurrentLinha();
        
        tabuleiro.matriz[c][l] = nome;
        tabuleiro.matriz[tempC][tempL] = String.valueOf((char)('a' + tempC)) + (tempL + 1);
        tabuleiro.mostrar();
}


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        jogo jogo = new jogo();
        jogo.comecar();

        String querMover = "";

        while (querMover != "N") {

            System.out.printf("\nquer mover a peça? S ou N?");
            querMover = sc.nextLine();

            switch (querMover) {
                case "N" -> querMover = "N";

                case "S" -> jogo.mover();

                default -> System.out.print("escreva S ou N  " + querMover);

            }
        }
    }
}
