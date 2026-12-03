/**
 * Categorias de motorista.
 *
 * A ordem das constantes importa: cada categoria permite dirigir
 * tudo o que as anteriores permitem (B < C < D < E).
 * A categoria A (motos) ficou de fora para simplificar o exemplo.
 */
public enum CategoriaCNH {

    B("Carros de passeio"),
    C("Caminhões"),
    D("Ônibus"),
    E("Carretas");

    private final String descricao;

    CategoriaCNH(String descricao) {
        this.descricao = descricao;
    }

    /** Verifica se esta CNH atende à categoria exigida pelo veículo. */
    public boolean permite(CategoriaCNH exigida) {
        // ordinal() é a posição da constante no enum: B=0, C=1, D=2, E=3
        return this.ordinal() >= exigida.ordinal();
    }

    @Override
    public String toString() {
        return name() + " - " + descricao;
    }
}
