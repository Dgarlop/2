package evaluableRA1.controller;

import java.util.List;
import java.util.logging.Logger;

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
