  package boletinSemaforo.ejercicio6;

import java.util.concurrent.Semaphore;

public class Restuarante {
	public static void main(String[] args) {
		//Se crea el semaforo
		Semaphore semaforo = new Semaphore(0);
		Semaphore semaforoClientes = new Semaphore(0);
		
		//Crear un cocinero
		Cocinero c = new Cocinero(semaforo,semaforoClientes);
		
		//Crear 3 comersales
		Cliente comersal = new Cliente(semaforo,semaforoClientes);
		Cliente comersal2 = new Cliente(semaforo,semaforoClientes);
		Cliente comersal3 = new Cliente(semaforo,semaforoClientes);
		
		//Creo hilos
		Thread h = new Thread(c);
		Thread h1 = new Thread(comersal);
		Thread h2 = new Thread(comersal2);
		Thread h3 = new Thread(comersal3);
		h.start();
		h1.start();
		h2.start();
		h3.start();
		
	}

}
