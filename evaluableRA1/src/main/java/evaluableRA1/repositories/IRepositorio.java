package evaluableRA1.repositories;

import java.util.List;
import java.util.Map;

import evaluableRA1.exception.EleccionesExceptions;
import evaluableRA1.models.ColegioElectoral;
import evaluableRA1.models.Sindicato;
import evaluableRA1.models.VotosSindicato;

public interface IRepositorio {
	public List<VotosSindicato> leerTodosRecuentosVotos() throws EleccionesExceptions;

    public void altaRecuento(VotosSindicato vs) throws EleccionesExceptions;
    
    public Map<Sindicato, List <ColegioElectoral>> votosPorSindicato(Sindicato s) throws EleccionesExceptions;

}
