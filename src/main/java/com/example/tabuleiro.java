package com.example;

public class tabuleiro{
public piece[][] matriz = new piece[8][8];


public tabuleiro(){

	}
    
public void mostrar() {
    for(int i = 0; i < 8; i++){ 
            for(int j = 0; j < 8; j++){
                if (matriz[i][j] == null){
                    char letter = (char) (i + 'a');
                    int number = j + 1;
                    System.out.printf(" " + letter + number);
                } else {
                    System.out.printf(" " + matriz[i][j].getNome());
                }
            }
            System.out.println();
        }

    }
}
	