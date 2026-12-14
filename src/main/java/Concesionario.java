import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

public class Concesionario {
    private final int nCoches;
    private final int nClientes;
    private final ArrayList<Cliente> clientes = new ArrayList<>();
    private final Queue <Integer> cochesLibres = new LinkedList<Integer>();
    private final Semaphore semaforo;

    private final Set<Integer> enUso = ConcurrentHashMap.newKeySet();
    private final AtomicInteger duplicados = new AtomicInteger();


    public Concesionario(int nCoches, int nClientes) {
        if (nCoches <= 0) {
            throw new IllegalArgumentException("nCoches debe ser mayor que 0");
        }
        this.nCoches = nCoches;
        this.nClientes = nClientes;
        this.semaforo = new Semaphore(nCoches, true);
    }

    public void probarCoches() {

        cochesLibres.clear();
        for (int i = 1; i <= nCoches; i++) {
            cochesLibres.add(i);
        }

        clientes.clear();
        for (int i = 1; i <= nClientes; i++) {
            Cliente c = new Cliente("Cliente " + i, semaforo, cochesLibres,
                    enUso, duplicados);
            clientes.add(c);
            c.start();
        }
        for (Cliente c : clientes) {
            try {
                c.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public int getNumCochesLibres() {
        return cochesLibres.size();
    }

    public int getPermisosSemaforo() {
        return semaforo.availablePermits();
    }

    public Queue<Integer> getCochesLibres() {
        return cochesLibres;
    }

    public int getDuplicados() {
        return duplicados.get();
    }
}

