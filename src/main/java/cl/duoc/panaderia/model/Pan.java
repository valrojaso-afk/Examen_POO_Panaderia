package cl.duoc.panaderia.model;

public class Pan extends Producto implements Despachable{

    private double pesoKilo;
    private boolean esIndustrial;

    public Pan(String codigo, String nombre, String estado, int precioBase, int stock, Categoria categoria, double pesoKilo, boolean esIndustrial) {
        super(codigo, nombre, estado, precioBase, stock, categoria);
        setPesoKilo(pesoKilo);
        this.esIndustrial = esIndustrial;
    }
    public double getPesoKilo() {
        return pesoKilo;
    }
    public void setPesoKilo(double pesoKilo) {
        if (pesoKilo <= 0) {
            throw new IllegalArgumentException("Ingrese un peso valido.");
        }
        this.pesoKilo = pesoKilo;
    }

    public boolean isEsIndustrial() {
        return esIndustrial;
    }

    public void setEsIndustrial(boolean esIndustrial) {

        this.esIndustrial = esIndustrial;
    }

    @Override
    public String getTipo() {
        return "Pan";
    }

    @Override
    public double calcularPrecioFinal() {
        double costo = getPrecioBase();
        if (esIndustrial) {
            costo = getPrecioBase() * 1.15;
        }
        return costo;
    }

    @Override
    public boolean isDisponibleDelivery() {
        return false;
    }
}
