package boletin1.alumnosEJ1.model;

public class Direccion {
	private int id;
	static int contador = 0;
	private String calle;
	private String ciudad;
	private String codigo_postal;
	private Estudiante estudiante_id;
	
	public Direccion(String calle, String ciudad, String codigo_postal, Estudiante estudiante_id) {
		super();
		this.id = contador ++;
		this.calle = calle;
		this.ciudad = ciudad;
		this.codigo_postal = codigo_postal;
		this.estudiante_id = estudiante_id;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCalle() {
		return calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public String getCodigo_postal() {
		return codigo_postal;
	}

	public void setCodigo_postal(String codigo_postal) {
		this.codigo_postal = codigo_postal;
	}

	public Estudiante getEstudiante_id() {
		return estudiante_id;
	}

	public void setEstudiante_id(Estudiante estudiante_id) {
		this.estudiante_id = estudiante_id;
	}

	@Override
	public String toString() {
		return "Direccion [id=" + id + ", calle=" + calle + ", ciudad=" + ciudad + ", codigo_postal=" + codigo_postal
				+ ", estudiante_id=" + estudiante_id + "]";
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
		if (!(obj instanceof Direccion))
			return false;
		Direccion other = (Direccion) obj;
		if (id != other.id)
			return false;
		return true;
	}
	
}
