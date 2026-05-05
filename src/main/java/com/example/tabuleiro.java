package com.example;
import com.example.piece;


public class tabuleiro{
public String[][] matriz = new String[8][8];


public tabuleiro(){
        
		for(int c = 0; c < 8; c++){
			for(int l = 0; l < 8; l++){ 
				char letter = (char) (c + 'a');
				int number = l + 1;
                matriz[c][l] = letter + "" + number;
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
	