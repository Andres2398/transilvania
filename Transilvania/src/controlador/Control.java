package controlador;

import java.util.Random;

import modelo.Logica;
import vista.Interfaz;

public class Control {
	Logica logica;
	Interfaz interfaz;

	public Control() {
		logica = new Logica();
		interfaz = new Interfaz();
	}

	public void start() {
		Random r = new Random();
		interfaz.pedirDimensiones();
		logica.setDimensionesTablero(5, 5);
		logica.llenarTablero();
		int tiempo = 0;
		while (tiempo <= 300) {
			if (tiempo % 2 == 0)
				logica.condeActua();

			if (tiempo % 5 == 0) {
				logica.vanHensingActua();
				interfaz.mostrarTablero(logica.getTablero());
			}
			if (tiempo % 10 == 0)
				logica.nuevosPersonajes();

			if (tiempo % 30 == 0) {
				if (r.nextBoolean()) {
					interfaz.pedirLuison();
					logica.luison();
				}
					

			}

			try {
				Thread.sleep(1000);
				tiempo++;
			} catch (InterruptedException e) {

				e.printStackTrace();
			}

		}

	}

}
