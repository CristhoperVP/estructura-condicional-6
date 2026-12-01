package ejercicio.n2.trabajo.pkg6;

import java.util.Scanner;
        
public class EjercicioN2Trabajo6 {

    public static void main(String[] args) {
     
        Scanner entrada = new
    Scanner (System.in);
            
        System.out.println("ingrese la nota del estudiante");
        double nota = entrada.nextDouble();
            
            if (nota >= 3.0){
            System.out.println("el estudiante aprobo");
             }else{
            System.out.println("el estudiante reprobo");
            }
    
    
    
    }
    
}
