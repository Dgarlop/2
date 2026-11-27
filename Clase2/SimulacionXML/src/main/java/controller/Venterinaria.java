package controller;

import java.util.List;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import model.Mascota;
import utiles.LecturaMascotas;

public class Venterinaria {
	public static void main(String[] args) {
		LecturaMascotas lM = new LecturaMascotas();
		Document doc = lM.getDocumentFromXML("venterinaria.xml");
		Element raiz = doc.getDocumentElement();
		List<Mascota> lMas = lM.leerVariasMascotas(raiz);
		System.out.println(lMas);
	}

}
