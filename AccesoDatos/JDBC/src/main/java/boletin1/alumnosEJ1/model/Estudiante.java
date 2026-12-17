package boletin1.alumnosEJ1.model;

import boletin1.alumnosEJ1.exception.AlumnosExceptions;

public class Estudiante {
	static int contador = 0;
	private int id;	
	private String nombre;
	private int edad;
	private String email;
	private Double nota_media;
	
	public Estudiante(String nombre, int edad, String email, Double nota_media) throws AlumnosExceptions {
		super();
		contador++;
		this.id = contador;
		this.nombre = nombre;
		this.email = email;
		if(edad > 0) {
			this.edad = edad;
		}else {
			throw new AlumnosExceptions("Edad tiene que ser mayor que 0");
		}
		if(nota_media >= 0 && nota_media <= 10) {
			this.nota_media = nota_media;
		}else {
			throw new AlumnosExceptions("La nota media tiene que estar entre 0 y 10");
		}
		
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Double getNota_media() {
		return nota_media;
	}
	public void setNota_media(Double nota_media) {
		this.nota_media = nota_media;
	}

	@Override
	public String toString() {
		return "Estudiante [id=" + id + ", nombre=" + nombre + ", edad=" + edad + ", email=" + email + ", nota_media="
				+ nota_media + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + id;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Estudiante))
			return false;
		Estudiante other = (Estudiante) obj;
		if (id != other.id)
			return false;
		return true;
	}
}
