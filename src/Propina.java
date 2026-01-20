public class Propina {

  /**
   * TODO: Implementar la logica.
   * Reglas:
   *  - subtotal >= 0
   *  - porcentajePropina entre 0 y 100
   *  - total = subtotal + subtotal*(porcentaje/100)
   *  - si una regla no se cumple: lanzar IllegalArgumentException
   */
  

  public static double totalConPropina(double subtotal, double porcentajePropina) {
    if (subtotal < 0) {
      throw new IllegalArgumentException("El subtotal debe ser mayor o igual a 0");
    }
    if (porcentajePropina < 0 || porcentajePropina > 100) {
      throw new IllegalArgumentException("El porcentaje de propina debe esstar entre 0 y 100");
    }
    return "El total a pagar es: "+ subtotal + subtotal * (porcentajePropina / 100);
  }
}
