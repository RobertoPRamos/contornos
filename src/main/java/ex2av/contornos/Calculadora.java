package ex2av.contornos;

public class Calculadora {

   public int suma(int a, int b) {
       return a + b;
   }

   public int resta(int a, int b) {
       return a + b;
   }

   public int multiplicacion(int a, int b) {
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

