package evaluableRA1.models;

import java.util.Objects;

public class ColegioElectoral {
	private String codigo;
	private String nombre;
	private String localidad;
	
	public ColegioElectoral() {
	}
	
	
	public ColegioElectoral(String codigo, String nombre, String localidad) {
		super();
		this.codigo = codigo;
		this.nombre = nombre;
		this.localidad = localidad;
	}


	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getLocalidad() {
		return localidad;
	}
	public void setLocalidad(String localidad) {
		this.localidad = localidad;
	}
	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(codigo));
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ColegioElectoral other = (ColegioElectoral) obj;
		return codigo == other.codigo;
	}
	@Override
	public String toString() {
		return "ColegioElectoral [codigo=" + codigo + ", nombre=" + nombre + ", localidad=" + localidad + "]";
	}
	
}
