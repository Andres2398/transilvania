package modelo;

public abstract interface Personajes {
	String nombre = null;
	int fila = 0;
	int columna = 0;

	public void moverse(int fila, int columna);

}
