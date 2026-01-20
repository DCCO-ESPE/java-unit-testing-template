package ec.espe.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PropinaTest {

  // Prueba que verifica el cálculo correcto con valores normales (subtotal: 100, propina: 10%)
  @Test
  void totalConPropina_calculaPropinaNormal() {
    double obtenido = Propina.totalConPropina(100.0, 10.0);
    assertEquals(110.0, obtenido, 0.000001);
  }

  // Prueba que valida que un subtotal negativo lanza IllegalArgumentException
  @Test
  void totalConPropina_subtotalNegativo_lanzaExcepcion() {
    assertThrows(IllegalArgumentException.class,
        () -> Propina.totalConPropina(-1.0, 10.0));
  }

  // Prueba que verifica que con 0% de propina el total es igual al subtotal
  @Test
  void totalConPropina_porcentajeCero_devuelveSubtotal() {
    double obtenido = Propina.totalConPropina(100.0, 0.0);
    assertEquals(100.0, obtenido, 0.000001);
  }

  // Prueba que verifica que con 100% de propina el total es el doble del subtotal
  @Test
  void totalConPropina_porcentajeCien_duplicaSubtotal() {
    double obtenido = Propina.totalConPropina(100.0, 100.0);
    assertEquals(200.0, obtenido, 0.000001);
  }

  // Prueba que valida que un porcentaje negativo lanza IllegalArgumentException
  @Test
  void totalConPropina_porcentajeNegativo_lanzaExcepcion() {
    assertThrows(IllegalArgumentException.class,
        () -> Propina.totalConPropina(100.0, -5.0));
  }

  // Prueba que valida que un porcentaje mayor a 100 lanza IllegalArgumentException
  @Test
  void totalConPropina_porcentajeMayorACien_lanzaExcepcion() {
    assertThrows(IllegalArgumentException.class,
        () -> Propina.totalConPropina(100.0, 150.0));
  }
}
