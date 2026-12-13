package cl.duoc.panaderia.dao;

import cl.duoc.panaderia.model.Categoria;
import cl.duoc.panaderia.model.Producto;
import java.util.List;

public interface ProductoDAO {

    List<Producto> obtenerTodos() throws PersistenciaException;

    List<Categoria> obtenerCategorias() throws PersistenciaException;

    void insertar(Producto producto) throws PersistenciaException;

    void actualizar(Producto producto) throws PersistenciaException;

    void eliminar(String codigo) throws PersistenciaException;

}
