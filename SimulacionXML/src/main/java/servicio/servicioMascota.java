package servicio;

import java.util.List;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import model.Mascota;
import utiles.LecturaMascotas;

public class servicioMascota {
	
	public List<Mascota> cargarSiHaceFalta(List<Mascota> lM) {
		if (lM == null) {
			LecturaMascotas lecM = new LecturaMascotas();
			Document doc = lecM.getDocumentFromXML("venterinaria.xml");
			Element raiz = doc.getDocumentElement();
			lM = lecM.leerVariasMascotas(raiz);
			}
		return lM;
	}
	
	public List<Mascota>  findAll(List<Mascota> lM) {
		cargarSiHaceFalta(lM);
		return lM;
		
	}

}
