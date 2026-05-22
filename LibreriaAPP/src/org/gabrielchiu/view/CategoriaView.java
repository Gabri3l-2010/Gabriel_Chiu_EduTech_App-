package org.gabrielchiu.view;
import java.util.List;
import java.util.Scanner;
import org.gabrielchiu.model.Categoria;

public class CategoriaView {
    private final Scanner leer = view Scanner(System.in);
    
    public int mostrarMenu() {
        System.out.println("\n--- GESTION DE CATEGORIAS ---");
        System.out.println("1. Registrar nueva categoria");
        System.out.println("2. listar todas las categorias");
        System.out.println("3. buscar un una categoria por ID");
        System.out.println("4. actalizar una categoria ");
        System.out.println("5. eliminar una categoria");
        System.out.println("6. Regresar el mnu principal");
        System.out.println(" seleccione una opcion ");
        return integer.parseInt(leer.nextLine());
    }
    
    public String solicitarNombre(){
        System.out.println("Ingrese el nombre de la categoria ");
        return leer.nextLine();
    }
    
    public int solicitarID(){
        System.out.println("Ingrese el ID de la categoria")
                return Integer.parseInt(leer.next());
                
    }
    // List = vector de objetos
    public void mostrarTodos(List<Categoria> categorias){
            System.out.println("\n LISTA DE CATEGORIAS +++ ");
            //FOR EACH = para vectores de objertos
            for (Categoria categoria : categorias) {
                System.out.println(categoria.getIdCategoria()+ " "+ cat.getNombreCategoria);
                      
            
        }
    }
    pubic void mostrarCtegoria(Categoria categoria){
            System.out.println("\nDETALLE DE CATEGORIA");
            System.out.println("ID " + categoria,getIdCategoria() );
            System.out.println("NOMBRE " + categoria.getNombreCategoria());
    }        
      public void mostrarMensaje(stringmensaje){
          System.out.println("mensaje");
      }      
}
