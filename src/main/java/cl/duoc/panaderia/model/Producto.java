package cl.duoc.panaderia.model;


public abstract class Producto {
    private String codigo;
    private String nombre;
    private String estado;
    private int precioBase;
    private int stock;
    private Categoria categoria;

    public Producto(String codigo, String nombre, String estado, int precioBase, int stock,  Categoria categoria) {
        setCodigo(codigo);
        setNombre(nombre);
        setEstado(estado);
        setPrecioBase(precioBase);
        setStock(stock);
        setCategoria(categoria);
    }

    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank() || !codigo.matches("(PAN|PAS)-\\d{3}")) {
            throw new IllegalArgumentException("El codigo debe tener formato PAN-000 O PAS-000.");
        }
        this.codigo = codigo.trim();
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        if (estado == null || estado.isBlank() || (!estado.equals("En preparación") && !estado.equals("Disponible") && !estado.equals("Agotado") && !estado.equals("Retirado"))) {
            throw new IllegalArgumentException("Ingrese una opcion valida.");
        }
        this.estado = estado.trim();
    }
    public int getPrecioBase() {
        return precioBase;
    }
    public void setPrecioBase(int precioBase) {
        if (precioBase <= 0) {
            throw new IllegalArgumentException("Ingrese un monto valido.");
        }
        this.precioBase = precioBase;
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Ingrese un stock valido.");
        }
        this.stock = stock;
    }
    public Categoria getCategoria() {
        return categoria;
    }
    public void setCategoria(Categoria categoria) {
        if (categoria == null) {
            throw new IllegalArgumentException("Ingrese una categoria valida.");
        }
        this.categoria = categoria;
    }

    public abstract String getTipo();

    public abstract double calcularPrecioFinal();

    public abstract boolean isDisponibleDelivery();


}
