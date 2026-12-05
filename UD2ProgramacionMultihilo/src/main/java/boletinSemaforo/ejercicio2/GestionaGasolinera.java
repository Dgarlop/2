package boletinSemaforo.ejercicio2;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class GestionaGasolinera {
	public static void main(String[] args) {
		 Semaphore sema = new Semaphore(3);
		 List<String> listaSurtidores = new ArrayList<String>();
		 listaSurtidores.add("Surtidor 1");
		 listaSurtidores.add("Surtidor 2");
		 listaSurtidores.add("Surtidor 3");
		 
		 /*for(int i; i<=8; i++) {
			 for(String c : listaSurtidores) {
				 String coche2 = "coche" + i.;
				 Coche coche = new Coche(sema, c);
			 }
			
		 }*/
	}

}
