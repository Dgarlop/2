package evaluableRA1.repositories;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.text.Utilities;

import evaluableRA1.exception.EleccionesExceptions;
import evaluableRA1.models.ColegioElectoral;
import evaluableRA1.models.Sindicato;
import evaluableRA1.models.VotosSindicato;
import evaluableRA1.utils.UtilsVotos;

public class Repository implements IRepositorio{
	private List<VotosSindicato> listVotos;
	private UtilsVotos utils;
	
	

	public Repository(String nombreFichero) {
		super();
		this.listVotos = new ArrayList<VotosSindicato>();
		this.utils = new UtilsVotos(nombreFichero);
	}

	@Override
	public List<VotosSindicato> leerTodosRecuentosVotos() throws EleccionesExceptions {
		if(this.listVotos == null || this.listVotos.isEmpty()) {
			this.listVotos = this.utils.leerVariasVotos(this.utils.getDocumentFromXML().getDocumentElement());
		}
		return this.listVotos;
	}

	@Override
	public void altaRecuento(VotosSindicato vs) throws EleccionesExceptions {
		this.utils.escribeVotacionesEnXML(vs,this.utils.getDocumentFromXML());
        this.listVotos.add(vs);
		
	}
	
	public Map<Sindicato, List <ColegioElectoral>> votosPorSindicato(Sindicato s) throws EleccionesExceptions{
		Map<Sindicato,List<ColegioElectoral>> mapa = new HashMap<Sindicato, List <ColegioElectoral>>();
		List<VotosSindicato> lvs = leerTodosRecuentosVotos();
		List <ColegioElectoral> listaColegios = new ArrayList<ColegioElectoral>();
		
		for(VotosSindicato vs2 : lvs) {
			if(vs2.getSindicato() == s) {
				listaColegios.add(vs2.getColegio());	
			}
		}
		mapa.put(s,listaColegios);
		return mapa;
	}

}
