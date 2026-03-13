package ex2av.contornos;

public class Ex2avContornos {

   public static void main(String[] args) {

       Calculadora calc = new Calculadora();

       int a = 10;
       int valor2 = 5;

       System.out.println("Suma: " + calc.suma(a, valor2));
       System.out.println("Resta: " + calc.resta(a, valor2));
       System.out.println("Multiplicación: " + calc.multiplica(a, valor2));
       System.out.println("División: " + calc.division(a, valor2));

       int[] numeros = {4, 6, 8, 10};

       Estadisticas est = new Estadisticas();
       System.out.println("Media: " + est.media(numeros));
   }
}