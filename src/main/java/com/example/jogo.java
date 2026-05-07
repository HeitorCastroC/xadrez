package com.example;
import java.util.Scanner;

import com.example.pecas.cavalo;

public class jogo {
    public tabuleiro tabuleiro;
    public cavalo cavalo;

    public jogo() {
        tabuleiro = new tabuleiro();
        cavalo = new cavalo(3,1);
        tabuleiro.matriz[3][1] = cavalo;
    }

    public void comecar() {
        tabuleiro.mostrar();
    }

    public void mover(){
        int inicialC = cavalo.getCurrentColuna();
        int inicialL = cavalo.getCurrentLinha();

        cavalo.move(tabuleiro.matriz);

        tabuleiro.matriz[inicialC][inicialL] = null;
        tabuleiro.matriz[cavalo.getCurrentColuna()][cavalo.getCurrentLinha()] = cavalo;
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
                case "N" : 
                    querMover = "N";
                    break;
                case "S" :
                    jogo.mover();
                    break;
                default :
                    System.out.print("escreva S ou N  " + querMover);
                    break;
            }
        }
    }
}
