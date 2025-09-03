package JavaTestJunit.test;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CalculadoraTest {
    private Calculadora calculadora;
    @Before
    public void calc(){
        calculadora = new Calculadora();
    }

    @Test
    public void testSuma(){
        int resultado = calculadora.suma(2, 4);
        assertEquals(6,resultado);
    }

    @Test
    public void testResta(){
        int resultado = calculadora.resta(5, 6);
        assertEquals(1,resultado);
    }

    @Test
    public void testPar(){
        String resultado = calculadora.par(4);
        assertEquals("Es Par",resultado);
    }

    @Test
    public void testFactorial(){
        int resultado = calculadora.factorial(3);
        assertEquals(6,resultado);
    }

}
