import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Habitacion habitacion = null;
        System.out.print("Nombre del huésped: ");
        String nombre = sc.nextLine();
        System.out.print("Número de noches: ");
        int noches = sc.nextInt();
        System.out.println("Seleccione tipo de habitación:");
        System.out.println("1. Simple");
        System.out.println("2. Suite");
        System.out.println("3. Familiar");
        int opcion = sc.nextInt();
        if (opcion == 1) {
            habitacion = new HabitacionSimple("HS01", noches, true);
        } else if (opcion == 2) {
            habitacion = new Suite("ST01", noches, true);
        } else if (opcion == 3) {
            System.out.print("Cantidad de personas: ");
            int personas = sc.nextInt();
            habitacion = new HabitacionFamiliar("HF01", noches, personas);
        } else {
            System.out.println("Opción inválida");
            System.exit(0);}
        double subtotal = habitacion.calcularHospedaje();
        double descuento = noches > 5 ? subtotal * 0.10 : 0;
        double iva = (subtotal - descuento) * 0.15;
        double total = subtotal - descuento + iva;
        // Factura
        System.out.println("\n===== FACTURA =====");
        System.out.println("Cliente: " + nombre);
        habitacion.mostrarDetalle();
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Descuento: $" + descuento);
        System.out.println("IVA (15%): $" + iva);
        System.out.println("TOTAL A PAGAR: $" + total);
    }
}