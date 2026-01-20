package ec.espe.demo;

public class Propina {

  /**
   * Calcula el total con propina.
   * Reglas:
   *  - subtotal >= 0
   *  - porcentajePropina entre 0 y 100
   *  - total = subtotal + subtotal*(porcentaje/100)
   *  - si una regla no se cumple: lanzar IllegalArgumentException
   */
  public static double totalConPropina(double subtotal, double porcentajePropina) {
    // Validar que el subtotal sea mayor o igual a 0
    if (subtotal < 0) {
      throw new IllegalArgumentException("El subtotal debe ser mayor o igual a 0");
    }
    
    // Validar que el porcentaje de propina esté entre 0 y 100
    if (porcentajePropina < 0 || porcentajePropina > 100) {
      throw new IllegalArgumentException("El porcentaje de propina debe estar entre 0 y 100");
    }
    
    // Calcular el total con propina
    return subtotal + subtotal * (porcentajePropina / 100);
  }
}
