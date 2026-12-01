package boletinSemaforo.ejercicio6;

import java.util.concurrent.Semaphore;

public class Cliente implements Runnable{
	private Semaphore semaforo;
	private Semaphore semaforoClientes;

	public Cliente(Semaphore semaforo,Semaphore semaforoClientes) {
		super();
		this.semaforo = semaforo;
		this.semaforoClientes = semaforoClientes;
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
