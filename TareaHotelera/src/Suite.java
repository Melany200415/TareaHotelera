public class Suite extends Habitacion {

    private boolean jacuzzi;
    private boolean servicioPremium;

    public Suite(String codigo, int noches, boolean servicioPremium) {
        super(codigo, "Suite", 80, noches);
        this.jacuzzi = true;
        this.servicioPremium = servicioPremium;
    }

    @Override
    public double calcularHospedaje() {
        double total = getTarifaBase() * getNumeroNoches();
        if (servicioPremium) {
            total += 30;
        }
        return total;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Tipo: Suite");
        System.out.println("Tarifa base: $" + getTarifaBase());
        System.out.println("Jacuzzi: " + jacuzzi);
        System.out.println("Servicio Premium: " + servicioPremium);
    }
}
