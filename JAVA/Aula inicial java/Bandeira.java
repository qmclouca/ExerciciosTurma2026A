public enum Bandeira {

    VERDE("Verde", 0.0),
    AMARELA("Amarela", 1.885),
    VERMELHA_PATAMAR_01("Vermelha - Patamar 01", 4.463),
    VERMELHA_PATAMAR_02("Vermelha - Patamar 02", 7.877);

    private final String descricao;
    private final double acrescimoPor100kWh;

    Bandeira(String descricao, double acrescimoPor100kWh) {
        this.descricao = descricao;
        this.acrescimoPor100kWh = acrescimoPor100kWh;
    }

    public String getDescricao() {
        return descricao;
    }

    public double calcularAcrescimo(double consumoLiquido) {
        if (consumoLiquido <= 0) return 0.0;
        return (consumoLiquido / 100.0) * acrescimoPor100kWh;
    }

    public static Bandeira fromOpcao(int opcao) {
        return switch (opcao) {
            case 1 -> VERDE;
            case 2 -> AMARELA;
            case 3 -> VERMELHA_PATAMAR_01;
            case 4 -> VERMELHA_PATAMAR_02;
            default -> throw new IllegalArgumentException("Opção de bandeira inválida: " + opcao);
        };
    }
}
