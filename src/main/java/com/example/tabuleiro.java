package com.example;

public class tabuleiro{
public String[][] matriz = new String[8][8];


public tabuleiro(){
        
		for(int l = 0; l < 8; l++){
			for(int n = 0; n < 8; n++){ 
				char letter = (char) (l + 'a');
				int number = n + 1;
                matriz[l][n] = letter + "" + number;
			}
		} 
	}
    
public void mostrar() {
    for(int i = 0; i < 8; i++){ 
            for(int j = 0; j < 8; j++){
                System.out.printf("  " + matriz[i][j]); 
            }
            System.out.println();
        }

    }
}
	