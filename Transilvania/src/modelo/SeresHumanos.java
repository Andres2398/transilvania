package modelo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class SeresHumanos implements Personajes{
	private static int contador = 0;
	private static List<String> nombres = new ArrayList<String>();
	private static List<String> ciudades = new ArrayList<>();
	private static List<String> profesiones = new ArrayList<>();
	
	private int id;
	private String nombre;
	private int latitud;
	private int longitud;
	private String ciudad;
	private char sexo;
	private int edad;
	private String profesion;
	private char estado;
	
	
	private Random r = new Random();

	public SeresHumanos() {
		contador++;
		id = contador;
		edad = 0;
		nombre = nombres.get(r.nextInt(nombres.size()));
		ciudad = ciudades.get(r.nextInt(ciudades.size()));
		profesion = profesiones.get(r.nextInt(profesiones.size()));
		estado='P';
		if (r.nextBoolean())
			sexo = 'M';
		else
			sexo = 'H';

	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getProfesion() {
		return profesion;
	}

	public void setProfesion(String profesion) {
		this.profesion = profesion;
	}

	public char getEstado() {
		return estado;
	}

	public void setEstado(char estado) {
		this.estado = estado;
	}

	static void llenarNombre() {
		nombres.addAll(Arrays.asList("Leonardo DiCaprio", "Scarlett Johansson", "Tom Hanks", "Emma Stone",
				"Dwayne Johnson", "Zendaya", "Keanu Reeves", "Taylor Swift", "Bad Bunny", "Beyoncé", "Shakira",
				"Ed Sheeran", "Billie Eilish", "The Weeknd", "Lionel Messi", "Cristiano Ronaldo", "LeBron James",
				"Serena Williams", "Michael Jordan", "Elon Musk", "Bill Gates", "Jeff Bezos", "Mark Zuckerberg",
				"Tim Cook", "Barack Obama", "Oprah Winfrey", "Greta Thunberg", "Malala Yousafzai", "David Attenborough",
				"Pope Francis"));

	}

	static void llenarCiudades() {
		ciudades.addAll(Arrays.asList("Nueva York", "Londres", "París", "Tokio", "Roma", "Madrid", "Barcelona",
				"Berlín", "Sídney", "Toronto", "Buenos Aires", "Ciudad de México", "Los Ángeles", "Chicago",
				"San Francisco", "Ámsterdam", "Lisboa", "Dubái", "Hong Kong", "Seúl", "Singapur", "Estambul",
				"Copenhague", "Viena", "Praga", "Moscú", "Río de Janeiro", "Lima", "Santiago", "Johannesburgo"));
	}

	static void llenarProfesiones() {
		profesiones.addAll(Arrays.asList("Médico", "Ingeniero", "Profesor", "Arquitecto", "Abogado", "Diseñador",
				"Chef", "Periodista", "Enfermero", "Programador", "Psicólogo", "Contador", "Electricista", "Carpintero",
				"Mecánico", "Fotógrafo", "Actor", "Músico", "Escritor", "Policía", "Bombero", "Piloto", "Veterinario",
				"Dentista", "Científico", "Farmacéutico", "Traductor", "Analista de datos", "Productor", "Consultor"));
	}

	

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getLatitud() {
		return latitud;
	}

	public void setLatitud(int latitud) {
		this.latitud = latitud;
	}

	public int getLongitud() {
		return longitud;
	}

	public void setLongitud(int longitud) {
		this.longitud = longitud;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public char getSexo() {
		return sexo;
	}

	public void setSexo(char sexo) {
		this.sexo = sexo;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getProfresion() {
		return profesion;
	}

	public void setProfresion(String profresion) {
		this.profesion = profresion;
	}

	public int getIdHumano() {
		return id;
	}

	public void setIdHumano(int id) {
		this.id = id;
	}

	@Override
	public void moverse(int fila, int columna) {
		setLatitud(fila);
		setLongitud(columna);
		
		
	}

}
