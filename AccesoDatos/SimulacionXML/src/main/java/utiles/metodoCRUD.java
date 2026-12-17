package utiles;

import java.util.List;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import model.Mascota;

public class metodoCRUD {
	//esta clase es temporal es solo para verificar que me funciona los metodos ya que no se muy bien como funciona la arquitectura por capas
	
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
	
	public void save(List<Mascota> lM, Mascota m) {
		cargarSiHaceFalta(lM);
			
	}

}