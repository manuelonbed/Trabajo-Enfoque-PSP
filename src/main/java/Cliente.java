import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

public class Cliente extends Thread {
    private String nombre;
    private Semaphore semaforo;
    private Queue <Integer> cola;
    private Set<Integer> enUso;
    private AtomicInteger duplicados;


    public Cliente(String nombre, Semaphore semaforo, Queue<Integer> cola,
                   Set<Integer> enUso, AtomicInteger duplicados) {
        this.nombre = nombre;
        this.semaforo = semaforo;
        this.cola = cola;
        this.enUso = enUso;
        this.duplicados = duplicados;
    }

    @Override
    public void run() {
        try {
            semaforo.acquire();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        int vehiculoUsado = 0;
        try {
            vehiculoUsado = usarVehiculo(cola);
            if (!enUso.add(vehiculoUsado)) duplicados.incrementAndGet();

            System.out.println(nombre + " ... probando vehiculo ... " + vehiculoUsado);
            Thread.sleep(300);
            System.out.println(nombre + " ... terminó de probar el vehículo ... " + vehiculoUsado);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            if (vehiculoUsado != 0) {
                enUso.remove(vehiculoUsado);
                liberarVehiculo(cola, vehiculoUsado);
            }
            semaforo.release();
        }
    }

    public int usarVehiculo (Queue <Integer> vehLibres) {
        synchronized(vehLibres) {
            return vehLibres.poll();
        }
    }

    public void liberarVehiculo (Queue <Integer> vehLibres, int vehiculoUsado) {
        synchronized(vehLibres) {
            vehLibres.add(vehiculoUsado);
        }
    }

}


