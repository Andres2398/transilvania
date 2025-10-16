package modelo;

import java.util.Random;

public class CondeDracul implements Personajes {
	String nombre = "Conde";
	int fila;
	int columna;
	Random r = new Random();

	public void infectar(Personajes[][] tablero) {
		int capacidadInfectar = r.nextInt(1, 9); // 1 a 8

		for (int i = -1; i <= 1; i++) {
			for (int j = -1; j <= 1; j++) {
				if ((i != 0 || j != 0) && capacidadInfectar > 0) { // celda válida y capacidad > 0

					int nuevaFila = fila + i;
					int nuevaCol = columna + j;

					// Comprobar límites
					if (nuevaFila >= 0 && nuevaFila < tablero.length && nuevaCol >= 0 && nuevaCol < tablero[0].length) {

						Personajes p = tablero[nuevaFila][nuevaCol];

						if (p instanceof SeresHumanos) {
							SeresHumanos sh = (SeresHumanos) p;

							if (sh.getEstado() == 'P') { // humano "sano"
								sh.setEstado('V'); // infectar
								capacidadInfectar--;

							}
						}
					}
				}
			}
		}

	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getFila() {
		return fila;
	}

	public void setFila(int fila) {
		this.fila = fila;
	}

	public int getColumna() {
		return columna;
	}

	public void setColumna(int columna) {
		this.columna = columna;
	}

	@Override
	public void moverse(int fila, int columna) {
		setFila(fila);
		setColumna(columna);

	}

}
