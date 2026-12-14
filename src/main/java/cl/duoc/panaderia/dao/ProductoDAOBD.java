package cl.duoc.panaderia.dao;

import cl.duoc.panaderia.config.ConexionBD;
import cl.duoc.panaderia.model.Categoria;
import cl.duoc.panaderia.model.Pan;
import cl.duoc.panaderia.model.Pastel;
import cl.duoc.panaderia.model.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAOBD implements ProductoDAO {
    private static final int TIPO_PAN = 1;
    private static final int TIPO_PASTEL = 2;


    @Override
    public List<Producto> obtenerTodos() throws PersistenciaException {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT codigo, id_tipo , p.id_categoria, nombre, estado, precio_base, stock, c.nombre_categoria, peso, es_Industrial, porcion, horneado FROM producto p JOIN categoria c ON p.id_categoria = c.id_categoria";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){

            while (rs.next()){
                String codigo = rs.getString("codigo");
                int idTipo = rs.getInt("id_tipo");
                String nombre = rs.getString("nombre");
                String estado = rs.getString("estado");
                int precioBase = rs.getInt("precio_base");
                int stock = rs.getInt("stock");

                Producto inst;

                Categoria cat = new Categoria(
                        rs.getInt("id_categoria"),
                        rs.getString("nombre_categoria")
                );
                if(idTipo == TIPO_PAN){
                    double pesoKilo = rs.getDouble("peso");
                    boolean esIndustrial = rs.getInt("es_industrial") == 1;
                   inst = new Pan(codigo,nombre, estado, precioBase, stock, cat, pesoKilo, esIndustrial);

                } else if (idTipo == TIPO_PASTEL) {
                    int porcion = rs.getInt("porcion");
                    boolean horneado = rs.getInt("horneado") == 1;
                    inst = new Pastel(codigo,nombre, estado, precioBase, stock, cat, porcion, horneado);

                }else {
                    continue;
                }
                productos.add(inst);
            }
            return productos;
        }catch (SQLException e){
            e.printStackTrace();
            throw new PersistenciaException("Error al intentar obtener la lista de productos ",e);
        }
    }

    @Override
    public void insertar(Producto producto) throws PersistenciaException {
        String sql = "INSERT INTO producto" + "( codigo, id_tipo ,id_categoria, nombre, estado, precio_base, stock, peso, es_industrial, porcion, horneado ) " + " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (
                Connection conn = ConexionBD.conectar();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, producto.getCodigo());
            ps.setInt(3, producto.getCategoria().getIdCategoria());
            ps.setString(4, producto.getNombre());
            ps.setString(5, producto.getEstado());
            ps.setInt(6, producto.getPrecioBase());
            ps.setInt(7, producto.getStock());

            if (producto instanceof Pan p) {
                ps.setInt(2, TIPO_PAN);
                ps.setDouble(8, p.getPesoKilo());
                ps.setInt(9, p.isEsIndustrial() ? 1 : 0);
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.INTEGER);

            } else if (producto instanceof Pastel pa) {
                ps.setInt(2, TIPO_PASTEL);
                ps.setNull(8, Types.DOUBLE);
                ps.setNull(9, Types.INTEGER);
                ps.setInt(10, pa.getPorcion());
                ps.setInt(11, pa.isHorneado() ? 1 : 0);

            }
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar el producto", e);

        }
    }

    @Override
    public void actualizar(Producto producto) throws PersistenciaException {
        String sql = "UPDATE producto SET id_tipo = ?, id_categoria = ?, nombre = ?, estado = ?, precio_base = ?, stock = ?, peso = ?, es_industrial = ?, porcion = ?, horneado = ? WHERE codigo = ?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(2, producto.getCategoria().getIdCategoria());
            ps.setString(3, producto.getNombre());
            ps.setString(4, producto.getEstado());
            ps.setInt(5, producto.getPrecioBase());
            ps.setInt(6, producto.getStock());
            ps.setString(11, producto.getCodigo());

            if(producto instanceof Pan p){
                ps.setInt(1, TIPO_PAN);
                ps.setDouble(7,p.getPesoKilo());
                ps.setInt(8, p.isEsIndustrial() ? 1 : 0);
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.INTEGER);

            } else if (producto instanceof Pastel pa) {
                ps.setInt(1, TIPO_PASTEL);
                ps.setNull(7, Types.DOUBLE);
                ps.setNull(8, Types.INTEGER);
                ps.setInt(9, pa.getPorcion());
                ps.setInt(10, pa.isHorneado() ? 1 : 0);
            }
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No se encontró el producto con código " + producto.getCodigo());
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar el producto.", e);
        }
    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {
        String sql = "DELETE FROM producto WHERE codigo = ?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo);
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No se encontró el producto con código " + codigo);

            }
        }catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar el producto", e);

        }


    }
    @Override
    public List<Categoria> obtenerCategorias() throws PersistenciaException {
        List<Categoria> categorias = new ArrayList<>();
        String sql = "SELECT id_categoria, nombre_categoria FROM categoria ORDER BY id_categoria";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                categorias.add(new Categoria(
                        rs.getInt("id_categoria"),
                        rs.getString("nombre_categoria")
                ));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al cargar las categorías desde Oracle.", e);
        }
        return categorias;
    }

}
