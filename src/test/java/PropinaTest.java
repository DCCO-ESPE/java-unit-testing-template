// Importa la anotación @Test
import org.junit.jupiter.api.Test;

// Importa de forma estática los métodos de aserción
import static org.junit.jupiter.api.Assertions.*;

// Clase de pruebas para el archivo EXTERNO
class PropinaTest {

    // PRUEBA 1: Caso estándar con valores diferentes (200 + 15%)
    @Test
    void totalConPropina_calculoEstandar() {
        // ARRANGE
        double subtotal = 200.0;
        double porcentaje = 15.0; // 15% de 200 es 30
        double esperado = 230.0;

        // ACT
        double obtenido = Propina.totalConPropina(subtotal, porcentaje);

        // ASSERT
        assertEquals(esperado, obtenido, 0.000001);
    }

    // PRUEBA 2: Subtotal con decimales complejos
    @Test
    void totalConPropina_subtotalConDecimales() {
        // Probamos precisión: 10.50 + 50% = 15.75
        double subtotal = 10.50;
        double porcentaje = 50.0;
        double esperado = 15.75;

        double obtenido = Propina.totalConPropina(subtotal, porcentaje);
        assertEquals(esperado, obtenido, 0.000001);
    }

    // PRUEBA 3: Propina del 0% (Debe mantener el valor original)
    @Test
    void totalConPropina_sinPropina_mantieneValor() {
        double subtotal = 80.0;
        double porcentaje = 0.0;
        
        double obtenido = Propina.totalConPropina(subtotal, porcentaje);
        assertEquals(80.0, obtenido, 0.000001);
    }

    // PRUEBA 4: Propina del 100% (Debe duplicar el valor pequeño)
    @Test
    void totalConPropina_dobleValor_alCienPorciento() {
        double subtotal = 5.0;
        double porcentaje = 100.0;
        
        double obtenido = Propina.totalConPropina(subtotal, porcentaje);
        assertEquals(10.0, obtenido, 0.000001);
    }

    // PRUEBA 5: Excepción por subtotal negativo extremo
    @Test
    void totalConPropina_error_subtotalMuyNegativo() {
        // Verificamos que proteja contra negativos grandes
        assertThrows(IllegalArgumentException.class,
                () -> Propina.totalConPropina(-5000.0, 10.0)
        );
    }

    // PRUEBA 6: Excepción por porcentaje negativo (Validación inferior)
    @Test
    void totalConPropina_error_porcentajeNegativo() {
        // El porcentaje no puede ser menor a 0
        assertThrows(IllegalArgumentException.class,
                () -> Propina.totalConPropina(100.0, -1.0) // -1% es inválido
        );
    }
}