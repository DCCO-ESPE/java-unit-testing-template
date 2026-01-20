package ec.espe.demo;

public class Propina {

  public static double totalConPropina(double subtotal, double porcentajePropina) {
    if(subtotal < 0){
      throw new IllegalArgumentException("Subtotal no puede ser negativo");
    }
    if(porcentajePropina < 0 || porcentajePropina > 100){
      throw new IllegalArgumentException("Porcentaje de propina fuera de rango");
    }
    
    double propina = subtotal * (porcentajePropina / 100);
    return subtotal + propina;
  }
}
