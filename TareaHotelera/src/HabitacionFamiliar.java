public class HabitacionFamiliar extends Habitacion {

    private int capacidadPersonas;
    private double descuentoFamiliar;

    public HabitacionFamiliar(String codigo, int noches, int capacidadPersonas) {
        super(codigo, "Habitación Familiar", 60, noches);
        if (capacidadPersonas > 0) {
            this.capacidadPersonas = capacidadPersonas;
        }
        this.descuentoFamiliar = 0.10; // 10%
    }

    @Override
    public double calcularHospedaje() {
        double subtotal = getTarifaBase() * getNumeroNoches();
        return subtotal - (subtotal * descuentoFamiliar);
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Tipo: Habitación Familiar");
        System.out.println("Tarifa base: $" + getTarifaBase());
        System.out.println("Capacidad: " + capacidadPersonas + " personas");
        System.out.println("Descuento familiar: " + (descuentoFamiliar * 100) + "%");
    }
}