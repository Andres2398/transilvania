package modelo;

import java.util.Iterator;
import java.util.Random;

public class Logica {
	SeresHumanos humanos[];
	Personajes tablero[][];
	Random r = new Random();
	VanHelsing van;
	CondeDracul conde;
	int indiceHumanos;

	public Logica() {
		SeresHumanos.llenarNombre();
		SeresHumanos.llenarCiudades();
		SeresHumanos.llenarProfesiones();
		humanos = new SeresHumanos[200];
		van = new VanHelsing();
		conde = new CondeDracul();
		indiceHumanos = 0;

		for (int i = 0; i < humanos.length; i++) {
			humanos[i] = new SeresHumanos();
		}

	}

	public VanHelsing getVan() {
		return van;
	}

	public void setVan(VanHelsing van) {
		this.van = van;
	}

	public CondeDracul getConde() {
		return conde;
	}

	public void setConde(CondeDracul conde) {
		this.conde = conde;
	}

	public int getIndiceHumanos() {
		return indiceHumanos;
	}

	public void setIndiceHumanos(int indiceHumanos) {
		this.indiceHumanos = indiceHumanos;
	}

	public SeresHumanos[] getHumanos() {
		return humanos;
	}

	public void setHumanos(SeresHumanos[] humanos) {
		this.humanos = humanos;
	}

	public Personajes[][] getTablero() {
		return tablero;
	}

	public void setDimensionesTablero(int filas, int columnas) {
		if ((filas < 5 || columnas < 5) || (filas > 12 || columnas > 12))
			tablero = new Personajes[5][5];

		else
			tablero = new Personajes[filas][columnas];
	}

	public void llenarTablero() {
		van.setFila(r.nextInt(tablero.length - 1));
		van.setColumna(r.nextInt(tablero[0].length - 1));
		conde.setFila(r.nextInt(tablero.length - 1));
		conde.setColumna(r.nextInt(tablero[0].length - 1));

		compararPosiciones();

		tablero[van.getFila()][van.getColumna()] = van;
		tablero[conde.getFila()][conde.getColumna()] = conde;

		llenarPersonajes();

	}

	private void llenarPersonajes() {
		for (int i = 0; i < tablero.length; i++) {
			for (int j = 0; j < tablero[0].length; j++) {
				if (tablero[i][j] == null) {
					tablero[i][j] = humanos[indiceHumanos];
					setIndiceHumanos(getIndiceHumanos() + 1);
				}
			}
		}

	}

	private void compararPosiciones() {
		while (van.getFila() == conde.getFila() && van.getColumna() == conde.getColumna()) {
			conde.setFila(r.nextInt(tablero.length));
			conde.setColumna(r.nextInt(tablero[0].length));
		}
	}

	public void vanHensingActua() {
		if (r.nextBoolean()) {
			van.matarVampiros(getTablero());
			moverPersonajes(van, van.getFila(), van.getColumna());

		}

	}

	public void condeActua() {
		conde.infectar(tablero);
		moverPersonajes(conde, conde.getFila(), conde.getColumna());
	}

	private void moverPersonajes(Personajes p, int filaActual, int colActual) {

		int nuevaFila = r.nextInt(tablero.length);
		int nuevaColumna = r.nextInt(tablero[0].length);

		Personajes destino = tablero[nuevaFila][nuevaColumna];

		// Evitar moverse sobre sí mismo
		if (destino == p)
			return;

		// CONDE DRÁCULA
		if (p instanceof CondeDracul) {
			CondeDracul conde = (CondeDracul) p;

			if (destino instanceof SeresHumanos) {
				SeresHumanos humano = (SeresHumanos) destino;

				if (humano.getEstado() == 'P') {
					humano.setEstado('P');;

				}
			}

			// Intercambio de posiciones (si destino no es humano sano)
			tablero[filaActual][colActual] = destino;
			tablero[nuevaFila][nuevaColumna] = p;

			// Actualizar coordenadas internas
			if (destino != null)
				destino.moverse(filaActual, colActual);
			p.moverse(nuevaFila, nuevaColumna);

			return;
		}

		// VAN HELSING
		if (p instanceof VanHelsing) {
			VanHelsing van = (VanHelsing) p;

			if (destino instanceof SeresHumanos) {
				SeresHumanos humano = (SeresHumanos) destino;

				if (humano.getEstado() == 'I') {
					van.depositarHumano(humano);
					tablero[filaActual][colActual] = null;
					tablero[nuevaFila][nuevaColumna] = p;
					p.moverse(nuevaFila, nuevaColumna);

					return;
				}
			}

			// Intercambio de posiciones
			tablero[filaActual][colActual] = destino;
			tablero[nuevaFila][nuevaColumna] = p;

			if (destino != null)
				destino.moverse(filaActual, colActual);
			p.moverse(nuevaFila, nuevaColumna);
		}
	}

	public void nuevosPersonajes() {
		int cantidadPersonajes=5;
		for (int i = 0; i < tablero.length; i++) {
			for (int j = 0; j < tablero[0].length; j++) {
				if(tablero[i][j]==null && cantidadPersonajes>0) {
					tablero[i][j]=humanos[indiceHumanos];
					indiceHumanos++;
					cantidadPersonajes--;
				}
			}
		}
		
	}

	public void luison() {
		
		
	}
}
