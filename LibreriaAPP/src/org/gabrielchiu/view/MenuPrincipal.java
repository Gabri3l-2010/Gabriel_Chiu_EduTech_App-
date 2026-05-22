package org.gabrielchiu.view;
import java.util.Scanner;

public class MenuPrincipal {
    //herramienta Scanner: lee daos del ususario
        private final Scanner leer = new Scanner(System.in);

public void iniciarSistema(){
    int opcion;
// Ciclo para el menu while
    do {
        System.out.println("--------------------------------------");
        System.out.println("    SISTEMA CENTRAL LIBRERIA - IN4CM   ");
        System.out.println("---------------------------------------");
        System.out.println("1. ENTRAR A CATEGORIAS");
        System.out.println("2. ENTRAR A EDITORIALES");
        System.out.println("3. ENTRAR A LIBROS");
        System.out.println("4. SALIR DEL SISTEMA");
        System.out.println("seleccione una opcion: ");
        
        opcion = Integer.parseInt(leer.nextLine());
        
        //swich / case
        switch (opcion) {
            case 1:
                //instanciar la vista CATEGORIA
                System.out.println("CATEGORIA");
                break;
                
            case 2:
                //instanciar la vista EDITORIALES 
                System.out.println("EDITORIALES");
                break;
                
            case 3
                 //instanciar la vista LIBROS
                 System.out.println("LIBROS");
                 break;
            case 4
                 System.out.println("\n Hata la proxima..");
                 break;
            default:
                System.out.println("no existe esta opcion")
                  
            default:
                throw new AssertionError();
        }
    } while (opcion != 4);
    System.out.println("\n Hasta la proxima.");
    
}



