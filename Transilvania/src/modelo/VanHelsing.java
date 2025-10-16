package modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class VanHelsing implements Personajes {
	String nombre = "Van Helsing";
	int fila;
	int columna;
	List<SeresHumanos> depositoVampiros = new ArrayList<SeresHumanos>();
	Random r;

	public VanHelsing() {
		r = new Random();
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

	public void matarVampiros(Personajes[][] tablero) {

		for (int i = -1; i <= 1; i++) { // Filas alrededor
			for (int j = -1; j <= 1; j++) { // Columnas alrededor
				// Saltar la celda central
				if (i != 0 || j != 0) {
					int nuevaFila = fila + i;
					int nuevaCol = columna + j;

					// Comprobar límites de la matriz
					if (nuevaFila >= 0 && nuevaFila < tablero.length && nuevaCol >= 0 && nuevaCol < tablero[0].length) {

						Personajes p = tablero[nuevaFila][nuevaCol];
						if (p instanceof SeresHumanos) {
							SeresHumanos sh = (SeresHumanos) p;

							// Comprobar si es vampiro
							if (sh.getEstado() == 'V') {
								depositarHumano((SeresHumanos) tablero[nuevaFila][nuevaCol]);
								tablero[nuevaFila][nuevaCol] = null;
							}
						}
					}
				}
			}
		}

		

	}

	public void depositarHumano(SeresHumanos humano) {
		depositoVampiros.add(humano);
		for (int i = 1; i < depositoVampiros.size(); i++) {
			SeresHumanos actual = depositoVampiros.get(i);
			int j = i - 1;

			// Mover los elementos mayores que 'actual' una posición a la derecha
			while (j >= 0 && depositoVampiros.get(j).getId() > actual.getId()) {
				depositoVampiros.set(j + 1, depositoVampiros.get(j));
				j--;
			}

			// Colocar 'actual' en la posición correcta
			depositoVampiros.set(j + 1, actual);
		}
	}

	@Override
	public void moverse(int fila, int columna) {
		setFila(fila);
		setColumna(columna);

	}

}
