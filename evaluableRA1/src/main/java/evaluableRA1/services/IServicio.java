package evaluableRA1.services;

import java.util.List;
import java.util.Map;

import evaluableRA1.exception.EleccionesExceptions;
import evaluableRA1.models.ColegioElectoral;
import evaluableRA1.models.Sindicato;
import evaluableRA1.models.VotosSindicato;

public interface IServicio {
	public List<VotosSindicato> leerTodosRecuentosVotos();
    public void altaRecuento(Sindicato sindicato, int numVotos, String codigo, String nombre, String localidad);
    public Map<Sindicato, List <ColegioElectoral>> votosPorSindicato(Sindicato s);

}
