package boletinSemaforo.ejercicio5;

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
		cocinar();
		
	}

	public void cocinar() {
		try {
			System.out.println("Empiezo a cocinar");
			Thread.currentThread().sleep(3000);
			System.out.println("He terminado de cocinar");
			semaforo.release(3); // suelta 3 huecos
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
