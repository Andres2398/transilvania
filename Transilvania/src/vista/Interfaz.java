package vista;

import java.util.Scanner;

import modelo.CondeDracul;
import modelo.Personajes;
import modelo.SeresHumanos;
import modelo.VanHelsing;

public class Interfaz {
	Scanner sc = new Scanner(System.in);

	public void mostrarTablero(Personajes[][] tablero) {
		for (int i = 0; i < tablero.length; i++) {
			System.out.println();
			for (int j = 0; j < tablero[0].length; j++) {
				if(tablero[i][j] instanceof VanHelsing)
					System.out.print("[ V ]");
				else if(tablero[i][j] instanceof CondeDracul)
					System.out.print("[ C ]");
				else if(tablero[i][j] instanceof SeresHumanos && ((SeresHumanos) tablero[i][j]).getEstado()=='P')
					System.out.print("[ P ]");
				else if(tablero[i][j] instanceof SeresHumanos && ((SeresHumanos) tablero[i][j]).getEstado()=='V')
					System.out.print("[ I ]");
				else
					System.out.print("[   ]");
			}
		}
		System.out.println();
		System.out.println();
	}

	public void pedirLuison() {
		System.out.println();
		
	}

	public void pedirDimensiones() {
		System.out.println("Introduce las");
		
	}

}
