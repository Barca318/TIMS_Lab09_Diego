import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {

    @Test
    public void testSuma() {

        Calculadora calc = new Calculadora();

        int resultado = calc.sumar(2,3);

        assertEquals(5, resultado);

    }
    @Test
    public void testResta(){

        Calculadora calc = new Calculadora();

        assertEquals(2, calc.restar(5,3));

    }
}