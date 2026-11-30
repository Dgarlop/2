package repo;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;
import org.xml.sax.SAXException;

import model.Especie;
import model.Mascota;

public class repoMascota {
	private Element creaElemento(String nombreElemento, String valorElemento, Element padre, Document documento) {
		Element elemento = documento.createElement(nombreElemento);
		Text texto = documento.createTextNode(valorElemento);
		padre.appendChild(elemento);
		elemento.appendChild(texto);
		return elemento;
	}
	private static final String RUTA_RESOURCES = "src/main/resources/";
	public Document getDocumentFromXML(String nombrefichero) {
		Document doc = null;
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder;
		try {
			builder = factory.newDocumentBuilder();

			doc = builder.parse(new File(RUTA_RESOURCES + "veterinaria.xml"));
		} catch (SAXException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ParserConfigurationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return doc;
	}
	public Mascota fromElement2Mascota(Element raiz) {
		Element elemetNombre = (Element) raiz.getElementsByTagName("nombre").item(0);
		String idText = raiz.getAttribute("id");
		String nombre = elemetNombre.getTextContent();
		String especie = raiz.getAttribute("especie");
		Mascota m = new Mascota();
		int id = Integer.parseInt(idText);
		m.setId(id);
		m.setNombre(nombre);
		m.setEspecie(Especie.valueOf(especie));
		return m;
	}
	public List<Mascota> leerVariasMascotas(Element raiz) {
		List<Mascota> lMas = new ArrayList<>();
		NodeList nodosMascotas = raiz.getElementsByTagName("mascota");
		for(int i = 0; i<nodosMascotas.getLength(); i ++) {
			Mascota l = this.fromElement2Mascota((Element) nodosMascotas.item(i));
			lMas.add(l);
		}
		return lMas;
	}

}
