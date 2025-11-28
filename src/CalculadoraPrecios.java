import java.util.Scanner;

public class CalculadoraPrecios {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedimos el precio base
        System.out.print("Introduce el precio base: ");
        double precioBase = sc.nextDouble();

        // Pedimos el tipo de cliente
        System.out.println("Tipos de cliente disponibles:");
        System.out.println("1. Estudiante");
        System.out.println("2. Adulto mayor");
        System.out.println("3. VIP");
        System.out.print("Selecciona el tipo de cliente (1-3): ");
        int tipoCliente = sc.nextInt();

        double descuento = 0.0;

        // Seleccionamos el descuento según el tipo de cliente
        switch (tipoCliente) {
            case 1:
                descuento = ConstantesDescuentos.descuentoEstudiante;
                break;
            case 2:
                descuento = ConstantesDescuentos.descuentoAdultoMayor;
                break;
            case 3:
                descuento = ConstantesDescuentos.descuentoVIP;
                break;
            default:
                System.out.println("Tipo de cliente no válido. No se aplicará descuento.");
        }

        // Aplicamos el descuento
        double precioConDescuento = precioBase - (precioBase * descuento);

        // Aplicamos el IVA
        double precioFinal = precioConDescuento + (precioConDescuento * ConstantesDescuentos.IVA);

        // Mostramos el resultado
        System.out.println("Precio final con descuento e IVA: " + precioFinal);

        sc.close();
    }
}
