/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete01;

/**
 *
 * @author reroes
 */
public class Ejemplo012 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int suma = 0;
        String reporte = "";
        System.out.println("Ciclo con incremente de contador de 5 en 5");            
      
        for (int i = 0; i < 10; i += 5) {
            suma = suma + i;
            reporte = String.format("%s%d\n", reporte, i);
        }
        
        reporte = String.format("%sCiclo con incremente de contador de 3 en 3\n",
                reporte);               
        
        for (int i = 0; i < 10; i += 3) {
            suma = suma + i;
            reporte = String.format("%s%d\n", reporte, i);
        }
        
        System.out.printf("%sSuma total de valores: %d\n", reporte, suma);
        
    }
    
}
