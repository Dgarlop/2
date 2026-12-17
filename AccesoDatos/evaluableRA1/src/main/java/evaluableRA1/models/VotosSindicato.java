package evaluableRA1.models;

import java.util.Objects;

public class VotosSindicato {
	private ColegioElectoral colegio;
	private Sindicato sindicato;
	private int numVotos;
	
	public VotosSindicato() {
		super();
	}
	public ColegioElectoral getColegio() {
		return colegio;
	}
	public void setColegio(ColegioElectoral colegio) {
		this.colegio = colegio;
	}
	public Sindicato getSindicato() {
		return sindicato;
	}
	public void setSindicato(Sindicato sindicato) {
		this.sindicato = sindicato;
	}
	public int getNumVotos() {
		return numVotos;
	}
	public void setNumVotos(int numVotos) {
		this.numVotos = numVotos;
	}
	@Override
	public int hashCode() {
		return Objects.hash(colegio, sindicato);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		VotosSindicato other = (VotosSindicato) obj;
		return Objects.equals(colegio, other.colegio) && sindicato == other.sindicato;
	}
	@Override
	public String toString() {
		return "VotosSindicato [colegio=" + colegio + "]";
	}
	
	

}
