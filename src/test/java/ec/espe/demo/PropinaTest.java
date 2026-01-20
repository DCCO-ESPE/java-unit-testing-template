package ec.espe.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PropinaTest {

  // PRUEBA 1: Cálculo básico (10 + 20% = 12)
  @Test
  void test1_calculoSimple() {
    double obtenido = Propina.totalConPropina(10.0, 20.0);
    assertEquals(12.0, obtenido, 0.000001);
  }

  // PRUEBA 2: Propina mínima del 1% (Caso borde bajo)
  @Test
  void test2_propinaMinimaUnoPorciento() {
    // 500 + 1% (que es 5) = 505
    double obtenido = Propina.totalConPropina(500.0, 1.0);
    assertEquals(505.0, obtenido, 0.000001);
  }

  // PRUEBA 3: Subtotal es CERO (Caso borde matemático)
  @Test
  void test3_subtotalCero() {
    // Si la cuenta es 0, el total con propina debe seguir siendo 0
    double obtenido = Propina.totalConPropina(0.0, 15.0);
    assertEquals(0.0, obtenido, 0.000001);
  }

  // PRUEBA 4: Propina alta pero válida (99%)
  @Test
  void test4_propinaCasiMaxima() {
    // 100 + 99% = 199
    double obtenido = Propina.totalConPropina(100.0, 99.0);
    assertEquals(199.0, obtenido, 0.000001);
  }

  // PRUEBA 5: Error por subtotal negativo pequeño (Validación lógica)
  @Test
  void test5_excepcionSubtotalNegativo() {
    assertThrows(IllegalArgumentException.class,
        () -> Propina.totalConPropina(-0.01, 10.0));
  }

  // PRUEBA 6: Error por porcentaje EXCESIVO (Validación superior)
  @Test
  void test6_excepcionPorcentajeMayorACien() {
    // Validamos que falle si se pide 101% de propina
    assertThrows(IllegalArgumentException.class,
        () -> Propina.totalConPropina(100.0, 101.0));
  }
}