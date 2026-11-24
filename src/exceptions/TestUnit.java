package exceptions;
/*
Un import dice a Java dove abita una parola che uso
Le due righe di import dicono "Queste parole stanno nella libreria
JUnit"
*/
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestUnit {

    @Test
    void leggiPositivo_setteTornaSette() {
        assertEquals(7, Esercizi3.leggiPositivo(7));
    }

    @Test
    void leggiPositivo_negativoLancia() {
        assertThrows(IllegalArgumentException.class,
            () -> Esercizi3.leggiPositivo(-2));
    }
}
