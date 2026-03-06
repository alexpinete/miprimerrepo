
package menu_conversiones;

import java.util.Scanner;


public class Menu_conversiones {

   
    public static void main(String[] args) {
        Scanner tecladoscanner = new Scanner (System.in);
        double a, b,metros,gramos,minutos; 
        char boton,salida='n';
   
        
        do{
            
        System.out.println("\n CONVERCION");
        System.out.println("1.-METROS A KILOMETROS");
        System.out.println("2.-GRAMOS A KILOGRAMOS ");
        System.out.println("3.-MINUTOS A HORAS");
            
             int teclado= tecladoscanner.nextInt();
             
        switch (teclado){
            case 1 -> {
                System.out.println("DAME LOS METROS");
                metros = tecladoscanner.nextDouble();
                double  kilometro=metros/1000;
                System.out.println("kilometro: "+kilometro);
                }
                
            case 2 -> {
                System.out.println("DAME LOS GRAMOS");
                gramos = tecladoscanner.nextDouble();
                double  kilogramos=gramos/1000;
                System.out.println("kilogramos: "+kilogramos);
                }
                
            case 3 -> {
                System.out.println("DAME LOS MINUTOS");
                minutos = tecladoscanner.nextDouble();
                double  horas=minutos/60;
                System.out.println("horas: "+horas);
                }
                  }
        
        System.out.println("si desea salir precione (n) ");
        boton = tecladoscanner.next().charAt(0);
                
        }while(boton !=salida);
        
        
        
    }
    
}
