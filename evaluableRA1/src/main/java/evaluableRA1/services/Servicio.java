package evaluableRA1.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import evaluableRA1.exception.EleccionesExceptions;
import evaluableRA1.models.ColegioElectoral;
import evaluableRA1.models.Sindicato;
import evaluableRA1.models.VotosSindicato;
import evaluableRA1.repositories.IRepositorio;
import evaluableRA1.repositories.Repository;

public class Servicio implements IServicio{
	private static final Logger logger = LogManager.getLogger(Servicio.class);
	 public  List<VotosSindicato> Listvotos;
	    public IRepositorio repo; 
	    public Servicio(String nombreFichero) {
	        this.repo = new Repository(nombreFichero);
	        this.Listvotos = new ArrayList<VotosSindicato>();
	    }

	@Override
	public List<VotosSindicato> leerTodosRecuentosVotos() {
		 try {
	            this.Listvotos = this.repo.leerTodosRecuentosVotos();
	        }catch (EleccionesExceptions e){
	            System.out.println(e.getMessage()); 
	        }
	        return this.Listvotos;
	}

	@Override
	public void altaRecuento(Sindicato sindicato, int numVotos, String codigo, String nombre, String localidad) {
		try {
			VotosSindicato vs = new VotosSindicato();
			ColegioElectoral ce = new ColegioElectoral();
			ce.setCodigo(codigo);
			ce.setLocalidad(localidad);
			ce.setNombre(nombre);
			vs.setColegio(ce);
			vs.setSindicato(sindicato);
			vs.setNumVotos(numVotos);
			if(this.Listvotos.contains(vs)) {
                throw new EleccionesExceptions("No puede haber dos mismos VotosSindicato");
            }
            this.repo.altaRecuento(vs);
            this.leerTodosRecuentosVotos();
		}
		catch (EleccionesExceptions e){
            logger.error(e.getMessage());
        }
	}
	public Map<Sindicato, List <ColegioElectoral>> votosPorSindicato(Sindicato s){
		Map<Sindicato,List<ColegioElectoral>> mapa = new HashMap<Sindicato, List <ColegioElectoral>>();
		try {
			mapa = this.repo.votosPorSindicato(s);
			
		}
		catch (EleccionesExceptions e){
            logger.error(e.getMessage());
        }
		return mapa;
	}

}
