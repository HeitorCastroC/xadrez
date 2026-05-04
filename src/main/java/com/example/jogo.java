package com.example;
import com.example.tabuleiro;
import com.example.piece;
import java.util.Scanner;

public class jogo {
    public tabuleiro tabuleiro;
    public piece peca;
     
    public jogo() {
        tabuleiro = new tabuleiro();
        peca = new piece(0,0);
    }

    public void comecar() {
        tabuleiro.mostrar();
    }
    public void mover() {
        peca.move(tabuleiro.matriz);
        System.out.printf("\n" + peca.currentColuna + " " + peca.currentLinha);
        
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        jogo jogo = new jogo();
        jogo.comecar();

        String querMover = "";

        while (querMover != "N"){

            System.out.printf("\nquer mover a peça? S ou N?");
            querMover = sc.nextLine();

            switch (querMover) {
            case "N" -> {}
            case "S" -> jogo.mover();
                
            default -> System.out.print("escreva S ou N  " + querMover);
                
            }

        }
    }
    
    
}
