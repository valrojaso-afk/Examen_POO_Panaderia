package cl.duoc.panaderia.repository;

import cl.duoc.panaderia.model.Categoria;
import cl.duoc.panaderia.model.Producto;
import java.util.List;
import cl.duoc.panaderia.dao.PersistenciaException;
import cl.duoc.panaderia.dao.ProductoDAO;
import cl.duoc.panaderia.dao.ProductoDAOBD;

    public class ProductoRepository {

        private static final int LIMITE_POR_CATEGORIA = 15; // Regla R2 de tu ficha
        private final ProductoDAO productoDAO;

        public ProductoRepository() {
            this.productoDAO = new ProductoDAOBD();
        }

        public List<Producto> listarTodos() throws PersistenciaException {
            return productoDAO.obtenerTodos();
        }

        public List<Categoria> listarCategorias() throws PersistenciaException {
            return productoDAO.obtenerCategorias();
        }

        public void registrar(Producto producto) throws PersistenciaException {
            validarLimiteCategoria(producto.getCategoria(), null);
            productoDAO.insertar(producto);
        }

        public void actualizar(Producto producto) throws PersistenciaException {
            validarLimiteCategoria(producto.getCategoria(), producto.getCodigo());
            productoDAO.actualizar(producto);
        }

        public void eliminar(String codigo) throws PersistenciaException {
            productoDAO.eliminar(codigo);
        }

        // Regla R2: Máximo 15 productos por categoría
        private void validarLimiteCategoria(Categoria categoria, String codigoActual) throws PersistenciaException {
            List<Producto> existentes = productoDAO.obtenerTodos();
            int contador = 0;

            for (Producto p : existentes) {
                boolean mismaCategoria = p.getCategoria().getIdCategoria() == categoria.getIdCategoria();
                boolean esOtroProducto = (codigoActual == null) || !p.getCodigo().equalsIgnoreCase(codigoActual);

                if (mismaCategoria && esOtroProducto) {
                    contador++;
                }
            }

            if (contador >= LIMITE_POR_CATEGORIA) {
                throw new IllegalArgumentException(
                        "La categoría '" + categoria.getNombreCategoria() + "' alcanzó su límite máximo de " + LIMITE_POR_CATEGORIA + " productos."
                );
            }
        }
    }
