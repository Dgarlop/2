package boletinSemaforo.ejercicio2;

import java.util.concurrent.Semaphore;

public class Coche implements Runnable{
	private Semaphore sema;
	private String nombre;

	
	public Coche(Semaphore sema, String nombre) {
		super();
		this.sema = sema;
		this.nombre = nombre;
	}
	@Override
	public void run() {
		repostar();
		
	}
	public void repostar () {
		try {
			sema.acquire();
			System.out.println("Repostando : " + this.nombre);
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		sema.release();
		System.out.println("Saliendo de repostar: " + this.nombre);
		
	}
}
