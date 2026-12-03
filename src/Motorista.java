import java.util.ArrayList;
import java.util.List;

public class Motorista implements Identificavel {

    private final String numeroCnh;
    private final String nome;
    private final CategoriaCNH categoria;
    private final List<Veiculo> veiculos = new ArrayList<>();

    public Motorista(String numeroCnh, String nome, CategoriaCNH categoria) {
        this.numeroCnh = numeroCnh;
        this.nome = nome;
        this.categoria = categoria;
    }

    @Override
    public String getId() {
        return numeroCnh;
    }

    public String getNome() {
        return nome;
    }

    public CategoriaCNH getCategoria() {
        return categoria;
    }

    public List<Veiculo> getVeiculos() {
        return veiculos;
    }

    /**
     * Relaciona um veículo a este motorista, atualizando os dois lados.
     * Retorna false se a CNH não permitir dirigir o veículo.
     */
    public boolean vincular(Veiculo veiculo) {
        if (!categoria.permite(veiculo.getCategoria().getCnhExigida())) {
            return false;
        }

        // Um veículo tem só um motorista: remove do anterior, se existir
        if (veiculo.getMotorista() != null) {
            veiculo.getMotorista().desvincular(veiculo);
        }

        veiculos.add(veiculo);
        veiculo.setMotorista(this);
        return true;
    }

    public void desvincular(Veiculo veiculo) {
        if (veiculos.remove(veiculo)) {
            veiculo.setMotorista(null);
        }
    }

    @Override
    public String toString() {
        return numeroCnh + " | " + nome + " | CNH " + categoria.name();
    }
}
