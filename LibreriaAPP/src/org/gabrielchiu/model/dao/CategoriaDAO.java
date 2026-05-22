package org.gabrielchiu.model.dao;

import java.util.List;
import org.gabrielchiu.model.Categoria;

public interface CategoriaDAO {
    //guardan la firma del metodo: es un metoso sin contenido
    //sirven para implementar obligatoriamente las firmas de metodo
    
    // CRUD
    
    boolean insertar(Categoria categoria);
    List<Categoria> listar();
    Categoria buscar(int id);
    boolean actualizar(Categoria categoria);
    boolean eliminar(int id);
}
