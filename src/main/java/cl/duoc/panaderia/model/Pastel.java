package cl.duoc.panaderia.model;

public class Pastel extends Producto implements Despachable{

    private int porcion;
    private boolean horneado;

    public Pastel(String codigo, String nombre, String estado, int precioBase, int stock, Categoria categoria, int porcion, boolean horneado) {
        super(codigo, nombre, estado, precioBase, stock, categoria);
        setPorcion(porcion);
        this.horneado = horneado;
    }

    public int getPorcion() {
        return porcion;
    }

    public void setPorcion(int porcion) {
        if (porcion <= 0 || porcion > 30) {
            throw new IllegalArgumentException("Ingrese una cantidad valida.");
        }

        this.porcion = porcion;
    }

    public boolean isHorneado() {
        return horneado;
    }

    public void setHorneado(boolean horneado) {

        this.horneado = horneado;
    }

    @Override
    public String getTipo() {
        return "Pastel";
    }

    @Override
    public double calcularPrecioFinal() {
        double costo = getPrecioBase();
        if (horneado) {
            costo = getPrecioBase() * 1.20;
        }
        return costo;
    }

    @Override
    public boolean isDisponibleDelivery() {

        return getStock() > 0 && "Disponible".equals(getEstado());
    }
}
