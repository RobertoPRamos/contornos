package ex2av.contornos;

public class Ex2avContornos {

   public static void main(String[] args) {

       Calculadora calc = new Calculadora();

       int a = 10;
       int b = 5;

       System.out.println("Suma: " + calc.suma(a, b));
       System.out.println("Resta: " + calc.resta(a, b));
       System.out.println("Multiplicación: " + calc.multiplicacion(a, b));
       System.out.println("División: " + calc.division(a, b));

       int[] numeros = {4, 6, 8, 10};

       Estadisticas est = new Estadisticas();
       System.out.println("Media: " + est.media(numeros));
   }
}