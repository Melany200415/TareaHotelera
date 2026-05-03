public class HabitacionSimple extends Habitacion {

    private boolean desayunoIncluido;
    private double costoServicioBasico;

    public HabitacionSimple(String codigo, int noches, boolean desayunoIncluido) {
        super(codigo, "Habitación Simple", 35, noches);
        this.desayunoIncluido = desayunoIncluido;
        this.costoServicioBasico = 10;
    }

    @Override
    public double calcularHospedaje() {
        double total = getTarifaBase() * getNumeroNoches();
        if (desayunoIncluido) {
            total += costoServicioBasico;
        }
        return total;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Tipo: Habitación Simple");
        System.out.println("Tarifa base: $" + getTarifaBase());
        System.out.println("Desayuno incluido: " + desayunoIncluido);
    }
}