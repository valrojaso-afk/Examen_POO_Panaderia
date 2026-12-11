package cl.duoc.panaderia.model;

public class Categoria {
    private int idCategoria;
    private String nombreCategoria;

    public Categoria(int idCategoria, String nombreCategoria) {
        setIdCategoria(idCategoria);
        setNombreCategoria(nombreCategoria);
    }
    public int getIdCategoria() {
        return idCategoria;
    }
    public void setIdCategoria(int idCategoria) {
        if (idCategoria <= 0) {
            throw new IllegalArgumentException("Ingrese una categoria valida.");
        }

        this.idCategoria = idCategoria;
    }
    public String getNombreCategoria() {
        return nombreCategoria;
    }
    public void setNombreCategoria(String nombreCategoria) {
        if (nombreCategoria == null || nombreCategoria.isBlank()) {
            throw new IllegalArgumentException("Ingrese una categoria valida.");
        }
        this.nombreCategoria = nombreCategoria;
    }
    @Override
    public String toString() { return nombreCategoria; }
}
