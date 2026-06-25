public class ContaEnergia {

    private final double consumo;
    private final double geracao;
    private final double tarifa;
    private final double taxaFixa;
    private final Bandeira bandeira;

    public ContaEnergia(double consumo, double geracao, double tarifa, double taxaFixa, Bandeira bandeira) {
        if (consumo < 0) throw new IllegalArgumentException("Consumo não pode ser negativo.");
        if (geracao < 0) throw new IllegalArgumentException("Geração não pode ser negativa.");
        if (tarifa < 0) throw new IllegalArgumentException("Tarifa não pode ser negativa.");
        if (taxaFixa < 0) throw new IllegalArgumentException("Taxa fixa não pode ser negativa.");

        this.consumo = consumo;
        this.geracao = geracao;
        this.tarifa = tarifa;
        this.taxaFixa = taxaFixa;
        this.bandeira = bandeira;
    }

    public double getConsumoLiquido() {
        return consumo - geracao;
    }

    public double getValorBase() {
        double consumoLiquido = getConsumoLiquido();
        if (consumoLiquido <= 0) {
            return taxaFixa;
        }
        return (consumoLiquido * tarifa) + taxaFixa;
    }

    public double getAcrescimoBandeira() {
        return bandeira.calcularAcrescimo(getConsumoLiquido());
    }

    public double getTotalAPagar() {
        return getValorBase() + getAcrescimoBandeira();
    }

    public boolean isExcedenteSolar() {
        return getConsumoLiquido() <= 0;
    }

    public Bandeira getBandeira() {
        return bandeira;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n=== Resultado ===\n");
        sb.append(String.format("Consumo líquido: %.2f kWh%n", getConsumoLiquido()));

        if (isExcedenteSolar()) {
            sb.append("Consumo líquido negativo: você gerou mais do que consumiu!\n");
            sb.append(String.format("Valor base (apenas taxa fixa): R$ %.2f%n", getValorBase()));
        } else {
            sb.append(String.format("Valor base (consumo × tarifa + taxa fixa): R$ %.2f%n", getValorBase()));
        }

        sb.append(String.format("Bandeira: %s%n", bandeira.getDescricao()));
        sb.append(String.format("Acréscimo de bandeira: R$ %.2f%n", getAcrescimoBandeira()));
        sb.append(String.format("Total a pagar: R$ %.2f%n", getTotalAPagar()));
        return sb.toString();
    }
}
