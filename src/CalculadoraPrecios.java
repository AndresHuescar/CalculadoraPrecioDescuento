import java.util.Scanner;
public class CalculadoraPrecios {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Pido el precio base
        System.out.print("Precio base: ");
        double precioBase = sc.nextDouble();
        sc.nextLine(); // Limpiar buffer del Scanner
        // Pido el tipo de cliente
        System.out.print("Tipo de cliente (estudiante/adultoMayor/vip/normal): ");
        String tipo = sc.nextLine().toLowerCase();
        // Determino el descuento según el tipo de cliente
        double descuento = switch (tipo) {
            case "estudiante" -> ConstantesDescuento.ESTUDIANTE;
            case "adultomayor" -> ConstantesDescuento.ADULTO_MAYOR;
            case "vip" -> ConstantesDescuento.VIP;
            default -> 0;
        };
        // Calculo precio con descuento
        double precioConDescuento = precioBase * (1 - descuento);
        // Aplico IVA
        double precioFinal = precioConDescuento * (1 + ConstantesDescuento.IVA);
        // Muestro el precio final
        System.out.println("Precio final: " + precioFinal + "€");
    }
}
