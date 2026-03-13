package ex2av.contornos;

/** 
 @author Roberto Pose
 * 
 * 
 */

public class Calculadora {

    /**
     * 
     * @param a primer entero a sumar
     * @param b segundo entero a sumar
     * @return devuelve la suma de a  y b.
     */
   public int suma(int a, int b) {
      
       return a + b;
   }
/**
 * 
 * @param a primer parametro a restar
 * @param b segundo parametro a restar
 * @return devuelve el resultado de la resta entre a y b.
 */
   public int resta(int a, int b) {
       return a + b;
   }

   public int multiplica(int a, int b) {
       int resultado = 0;

       for (int i = 0; i <= b; i++) {
           resultado += a;
       }

       return resultado;
   }

   public int division(int a, int b) {

       if (b == 0) {
           return 0;
       }

       return a / b;
   }
}

