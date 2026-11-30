package evaluableRA1.utils;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;
import org.xml.sax.SAXException;

import evaluableRA1.exception.EleccionesExceptions;
import evaluableRA1.models.ColegioElectoral;
import evaluableRA1.models.Sindicato;
import evaluableRA1.models.VotosSindicato;

public class UtilsVotos {
	private static final String RUTA_RESOURCES = "src/main/resources/";
	private File ficheroEscribir;

	public UtilsVotos(String nombreFichero) {
		this.ficheroEscribir = new File(RUTA_RESOURCES, nombreFichero);
	}

	public Document getDocumentFromXML() throws EleccionesExceptions {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder;
		Document doc = null;
		try {
			builder = factory.newDocumentBuilder();

			doc = builder.parse(this.ficheroEscribir);
		} catch (SAXException | IOException e) {
			throw new EleccionesExceptions("Error leyendo el archivo XML");
		} catch (ParserConfigurationException e) {
			throw new EleccionesExceptions("Error leyendo el archivo XML");
		}
		return doc;
	}
	public VotosSindicato fromElement2Votos(Element raiz) throws EleccionesExceptions{
		VotosSindicato vs = new VotosSindicato();
		if(raiz.getAttribute("sindicato") != null){
			String sindicatoString = raiz.getAttribute("sindicato");
			sindicatoString.toUpperCase();
			Sindicato sin = null; 
			switch (sindicatoString) { 
				case "ANPE":
					sin = Sindicato.ANPE;
					break;
				case "CCOO":
					sin = Sindicato.CCOO;
					break;
				case "CGT":
					sin = Sindicato.CGT;
					break;
				case "CSIF":
					sin = Sindicato.CSIF;
				case "UGT":
					sin = Sindicato.UGT;
				case "USTEA":
					sin = Sindicato.USTEA;
					break;
			}

			if (sin != null) {
				vs.setSindicato(sin);
			}
		
		}
		if (raiz.getElementsByTagName("colegio").item(0) == null){
			throw new EleccionesExceptions("El colegio no puede ser nulo");
		}
		else {
			ColegioElectoral ce = fromElement2Colegio((Element) raiz.getElementsByTagName("colegio").item(0));
			vs.setColegio(ce);
		}
		try {
			if (Integer.parseInt(raiz.getElementsByTagName("numVotos").item(0).getTextContent()) <= 0 && !raiz.getElementsByTagName("numVotos").item(0).getTextContent().isEmpty() && !(raiz.getElementsByTagName("numVotos").item(0).getTextContent() == null)){
	
			}
			int numerVotos = Integer.parseInt(raiz.getElementsByTagName("numVotos").item(0).getTextContent());
			vs.setNumVotos(numerVotos);
			return vs;
		}catch(NumberFormatException e) {
			throw new EleccionesExceptions("Error en numero de votos");
			
		}
	}
	
	public List<VotosSindicato> leerVariasVotos(Element raiz) {
		List<VotosSindicato> lVotos= new ArrayList<VotosSindicato>();
		NodeList nodosVotos = raiz.getElementsByTagName("votosSindicato");
		for(int i = 0; i<nodosVotos.getLength(); i ++) {
			try {
				VotosSindicato vs = this.fromElement2Votos((Element) nodosVotos.item(i));
				lVotos.add(vs);
			}catch (EleccionesExceptions e) {
				System.out.println("Error en la entidad " + i + ": " + e.getMessage());
			}
		}
		return lVotos;
	}
	
	private ColegioElectoral fromElement2Colegio(Element raiz) throws EleccionesExceptions {
		ColegioElectoral ce = new ColegioElectoral();
		if (raiz.getAttribute("codigo") == null ||raiz.getAttribute("codigo").isEmpty() ) {
			throw new EleccionesExceptions("El codigo del coelgio no puede ser nulo");
		}
		ce.setCodigo(raiz.getAttribute("codigo"));
		if (raiz.getElementsByTagName("nombre").item(0) == null) {
			throw new EleccionesExceptions("El nombre del coelgio no puede ser nulo");
		}
		ce.setNombre(raiz.getElementsByTagName("nombre").item(0).getTextContent());
		if (raiz.getElementsByTagName("localidad").item(0) == null) {
			throw new EleccionesExceptions("La localidad del colegio no puede ser nulo");
		}
		ce.setLocalidad(raiz.getElementsByTagName("localidad").item(0).getTextContent());
		return ce;
	}
	
	
	public void escribeVotacionesEnXML (VotosSindicato vs, Document doc) throws EleccionesExceptions{
		Element raiz = doc.getDocumentElement();
		Element votosSindicato = this.creaElemento("votosSindicato", null, raiz, doc);
		
		if (vs.getSindicato() != null) {
			votosSindicato.setAttribute("sindicato", vs.getSindicato().toString());
		}
		if (vs.getColegio() != null) {
			Element colegio = this.creaElemento("colegio", null, votosSindicato, doc);
			Element nombre = this.creaElemento("nombre", vs.getColegio().getNombre(), colegio, doc);
			Element localidad = this.creaElemento("localidad", vs.getColegio().getLocalidad(), colegio, doc);
		}
		Element numeroVotos = this.creaElemento("numVotos", Integer.toString(vs.getNumVotos()), votosSindicato, doc);

	}
	
	
	private Element creaElemento(String nombreElemento, String valorElemento, Element raiz, Document documento) {
		Element elemento = documento.createElement(nombreElemento);
		raiz.appendChild(elemento);
		if (valorElemento != null) {
			Text texto = documento.createTextNode(valorElemento);
			elemento.appendChild(texto);
		}
		return elemento;
	}
	
	private void escribeDocumentoEnFichero(Document documento) throws EleccionesExceptions {
		TransformerFactory transformerFactory = TransformerFactory.newInstance();
		Transformer transformer;
		try {
			transformer = transformerFactory.newTransformer();
			DOMSource source = new DOMSource(documento);
			StreamResult resultado = new StreamResult(this.ficheroEscribir);
			transformer.transform(source, resultado);
		} catch (TransformerException e) {
			throw new EleccionesExceptions("Error escribiendo el documento");
		}
	}

}
