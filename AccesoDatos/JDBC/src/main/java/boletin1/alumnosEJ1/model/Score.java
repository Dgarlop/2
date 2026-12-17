package boletin1.alumnosEJ1.model;

public class Score {
	/*
	 * id             INT AUTO_INCREMENT PRIMARY KEY,
    tipo           VARCHAR(30)  NOT NULL,   -- examen, practica, proyecto...
    puntuacion     DECIMAL(4,2) NOT NULL CHECK (puntuacion BETWEEN 0 AND 10),
    estudiante_id  INT          NOT NULL,
	 * */
	private int id;
	static int contador = 0;
	private String tipo;
	private Double puntuacion;
	private Estudiante estudiante_id;
	public Score(String tipo, Double puntuacion, Estudiante estudiante_id) {
		super();
		this.id = contador ++;
		this.tipo = tipo;
		this.puntuacion = puntuacion;
		this.estudiante_id = estudiante_id;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public Double getPuntuacion() {
		return puntuacion;
	}
	public void setPuntuacion(Double puntuacion) {
		this.puntuacion = puntuacion;
	}
	public Estudiante getEstudiante_id() {
		return estudiante_id;
	}
	public void setEstudiante_id(Estudiante estudiante_id) {
		this.estudiante_id = estudiante_id;
	}

	@Override
	public String toString() {
		return "Score [id=" + id + ", tipo=" + tipo + ", puntuacion=" + puntuacion + ", estudiante_id=" + estudiante_id
				+ "]";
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
		if (!(obj instanceof Score))
			return false;
		Score other = (Score) obj;
		if (id != other.id)
			return false;
		return true;
	}
}
