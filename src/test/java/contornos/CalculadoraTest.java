/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contornos;
import ex2av.contornos.*;


/**
 *
 * @author alumnado
 */
public class CalculadoraTest {
    
    
    public void testSuma(){
        System.out.println("Test suma");
                int a = 10;
                int b = 5;
                Calculadora calc = new Calculadora();
                int resultado = calc.suma(a,b);
                assertEquals(15,resultado);
                
    }
    public void testResta(){
        
    }
    
}
