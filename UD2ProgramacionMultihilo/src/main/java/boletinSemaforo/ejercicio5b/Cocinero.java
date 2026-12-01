package boletinSemaforo.ejercicio5b;

import java.util.concurrent.Semaphore;

public class Cocinero implements Runnable {
	private Semaphore semaforo;
	private String hilo;

	public Cocinero(Semaphore semaforo, String hilo) {
		super();
		this.semaforo = semaforo;
		this.hilo = hilo;
	}

	@Override
	public void run() {
		while(true) {
			menu();
		}
		
	}
	public void menu() {
		try {
			System.out.println("Empiezo a cocinar el menu");
			Thread.currentThread().sleep(3000);
			System.out.println("He terminado de cocinar el menu");
			semaforo.release(2); // suelta 2 huecos
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
