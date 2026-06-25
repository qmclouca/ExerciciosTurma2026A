import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("=== Cálculo de Conta de Energia com Energia Solar ===\n");

        System.out.print("Consumo mensal (kWh): ");
        double consumo = scanner.nextDouble();

        System.out.print("Geração solar mensal (kWh): ");
        double geracao = scanner.nextDouble();

        System.out.print("Tarifa da energia (R$/kWh): ");
        double tarifa = scanner.nextDouble();

        System.out.print("Taxa fixa - iluminação pública (R$): ");
        double taxaFixa = scanner.nextDouble();

        System.out.println("\nSelecione a bandeira tarifária:");
        for (Bandeira b : Bandeira.values()) {
            System.out.printf("%d - %s%n", b.ordinal() + 1, b.getDescricao());
        }
        System.out.print("Bandeira: ");
        int opcao = scanner.nextInt();

        try {
            Bandeira bandeira = Bandeira.fromOpcao(opcao);
            ContaEnergia conta = new ContaEnergia(consumo, geracao, tarifa, taxaFixa, bandeira);
            System.out.println(conta);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
