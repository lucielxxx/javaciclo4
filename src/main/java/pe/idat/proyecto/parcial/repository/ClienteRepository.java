package pe.idat.proyecto.parcial.repository;

import org.springframework.stereotype.Repository;
import pe.idat.proyecto.parcial.model.Cliente;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class ClienteRepository {
    // aqui creamos la base de datos
    private final Map<Long, Cliente> clientes = new ConcurrentHashMap<>();
    private Long idAcual = 1L;

   //crear o actualizar clietne
    public Cliente guardar(Cliente cliente){
        if (cliente.getId()==null){
            cliente.setId(idAcual++);
        }
        clientes.put(cliente.getId(),cliente);
        return cliente;
    }
    //---------------------------------------------------------------------
    // Listar clientes
        public List<Cliente> obtenerTodos(){
        return  new ArrayList<>(clientes.values());
        }
    //********************************************************************


    //Buscar clintes por id
    public Cliente buscarPorId(Long id){
        return clientes.get(id);

    }
   //--------------------------------------------------------------------------------

     //Eliminar cliente por id
    public boolean eliminarPorId(Long id){
        return clientes.remove(id) != null;

    }
    //------------------------------------------------------

    // verificar si existe un cliente con un ID
       public  boolean existePorId(Long id){
           return clientes.containsKey(id);
       }
    //****************************************************


}

