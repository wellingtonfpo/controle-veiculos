/**
 * Categorias de veículo. Cada uma sabe qual CNH é exigida.
 */
public enum CategoriaVeiculo {

    HATCH(CategoriaCNH.B),
    SEDAN(CategoriaCNH.B),
    SUV(CategoriaCNH.B),
    PICAPE(CategoriaCNH.B),
    CAMINHAO(CategoriaCNH.C),
    ONIBUS(CategoriaCNH.D),
    CARRETA(CategoriaCNH.E);

    private final CategoriaCNH cnhExigida;

    CategoriaVeiculo(CategoriaCNH cnhExigida) {
        this.cnhExigida = cnhExigida;
    }

    public CategoriaCNH getCnhExigida() {
        return cnhExigida;
    }

    @Override
    public String toString() {
        return name() + " (exige CNH " + cnhExigida.name() + ")";
    }
}
