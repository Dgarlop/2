package evaluableRA1.controller;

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
import evaluableRA1.services.IServicio;
import evaluableRA1.services.Servicio;

public class Controlador {
	private static final Logger logger = LogManager.getLogger(Servicio.class);
	public static void main(String[] args) {
		IServicio svc = new Servicio("votos.xml");
		List<VotosSindicato> lista = svc.leerTodosRecuentosVotos();
		logger.debug(lista);
		
		
		svc.altaRecuento(Sindicato.ANPE, 1000, "SE-pr", "Mesa Sevilla Centro","Sevilla");
		
		Map<Sindicato,List<ColegioElectoral>> mapa = svc.votosPorSindicato(Sindicato.ANPE);
		logger.debug(mapa);


	}

}
