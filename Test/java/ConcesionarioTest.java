import org.junit.jupiter.api.Test;
import java.util.HashSet;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ConcesionarioTest {

    @Test
    void clientesUsanElMismoCoche() {
        int nCoches = 5;
        int nClientes = 100;
        Concesionario c = new Concesionario(nCoches, nClientes);
        c.probarCoches();
        assertEquals(0, c.getDuplicados());
    }

    @Test
    void granVolumenDeClientes() {
        int nCoches = 4;
        int nClientes = 2000;
        Concesionario c = new Concesionario(nCoches, nClientes);
        c.probarCoches();
        assertEquals(nCoches, c.getPermisosSemaforo());
        assertEquals(nCoches, c.getNumCochesLibres());
    }

    @Test
    void clientesSinCoches() {
        assertThrows(IllegalArgumentException.class, () -> new Concesionario(0, 5));
    }


}