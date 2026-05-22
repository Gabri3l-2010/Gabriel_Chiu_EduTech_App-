package org.gabrielchiu.model.dao;

import java.util.ArrayList;
import java.util.List;
import org.gabrielchiu.model.Categoria;
import java.sql.Connection;
import java.sql.CallableStatement;
public class CategoriaDAOImpl implements CategoriaDAO{

    @Override
    public boolean insertar(Categoria categoria) {
        return false;
    }

    @Override
    public <Categoria> listar <error>() {
        List<Categoria> categorias = new ArrayList<>();
        String consulta ="(call sp_listarcategorias()}";
        try (Conection conexion = Conexion.conectar (){
            CallableStatement call = conexion.prepareCall(consulta);
            ResulSet resultado = call.executeQuery()) 
          
            
            while (true) {
        }
        } catch (Exceprion e)
            }    
       return null;
    }

    @Override
    public Categoria buscar(int id) {
        return null;
    }

    @Override
    public boolean actualizar(Categoria categoria) {
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        return false;
    }
    
}
