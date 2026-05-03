public abstract class Habitacion {

    // Atributos
    private String codigo;
    private String tipoHabitacion;
    private double tarifaBase;
    private int numeroNoches;
    private boolean disponible;

    // Constructor
    public Habitacion(String codigo, String tipoHabitacion, double tarifaBase, int numeroNoches) {
        this.codigo = codigo;
        this.tipoHabitacion = tipoHabitacion;
        setTarifaBase(tarifaBase);
        setNumeroNoches(numeroNoches);
        this.disponible = true;
    }
    // Métodos abstractos
    public abstract double calcularHospedaje();
    public abstract void mostrarDetalle();
    public boolean verificarDisponibilidad() {
        return disponible;
    }
    public double calcularPago(int noches){
        return tarifaBase * noches;
    }
    public double calcularPago(int noches,double descuento){
        return (tarifaBase * noches) - descuento;
    }
    // Getters y Setters
    public String getCodigo() {
        return codigo;
    }
    public String getTipoHabitacion() {
        return tipoHabitacion;
    }
    public double getTarifaBase() {
        return tarifaBase;
    }
    public void setTarifaBase(double tarifaBase) {
        if (tarifaBase > 0) {
            this.tarifaBase = tarifaBase;
        }
    }
    public int getNumeroNoches() {
        return numeroNoches;
    }
    public void setNumeroNoches(int numeroNoches) {
        if (numeroNoches > 0) {
            this.numeroNoches = numeroNoches;
        }
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
