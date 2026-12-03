public class Veiculo implements Identificavel {

    private final String placa;
    private final String modelo;
    private final CategoriaVeiculo categoria;
    private Motorista motorista; // null = veículo sem motorista

    public Veiculo(String placa, String modelo, CategoriaVeiculo categoria) {
        this.placa = placa;
        this.modelo = modelo;
        this.categoria = categoria;
    }

    @Override
    public String getId() {
        return placa;
    }

    public CategoriaVeiculo getCategoria() {
        return categoria;
    }

    public Motorista getMotorista() {
        return motorista;
    }

    public void setMotorista(Motorista motorista) {
        this.motorista = motorista;
    }

    @Override
    public String toString() {
        String nomeMotorista = (motorista == null) ? "sem motorista" : motorista.getNome();
        return placa + " | " + modelo + " | " + categoria.name() + " | " + nomeMotorista;
    }
}
