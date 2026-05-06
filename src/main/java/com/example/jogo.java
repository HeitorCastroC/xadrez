package com.example;
import java.util.Scanner;

public class jogo {
    public tabuleiro tabuleiro;
    public cavalo cavalo;

    public jogo() {
        tabuleiro = new tabuleiro();
        cavalo = new cavalo(3,1);
    }

    public void comecar() {
        tabuleiro.mostrar();
    }

    public void mover(){
        int c = cavalo.getCurrentColuna();
        int l = cavalo.getCurrentLinha();
        String nome = cavalo.getNome();

        int tempC = cavalo.getCurrentColuna();
        int tempL = cavalo.getCurrentLinha();
    
        cavalo.move(tabuleiro.matriz);

        c = cavalo.getCurrentColuna();
        l = cavalo.getCurrentLinha();
        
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
