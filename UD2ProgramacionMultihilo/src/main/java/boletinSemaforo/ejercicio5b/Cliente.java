package boletinSemaforo.ejercicio5b;

import java.util.concurrent.Semaphore;

public class Cliente implements Runnable{
	private Semaphore semaforo;

	public Cliente(Semaphore semaforo) {
		super();
		this.semaforo = semaforo;
	}
	@Override
	public void run() {
		comer();
		
	}
	public void comer() {	
		try {
			
			semaforo.acquire();
			System.out.println("Comiendo");
			System.out.println("He terminado de comer");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	

}
