package ex2av.contornos;

public class Estadisticas {

   public double media(int[] numeros) {

       int suma = 0;

       for (int n : numeros) {
           suma += n;
       }

       return suma / numeros.length;
   }
}
