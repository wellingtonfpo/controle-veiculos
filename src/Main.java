import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    private static final Entrada entrada = new Entrada();
    private static final Repositorio<Veiculo> veiculos = new Repositorio<>();
    private static final Repositorio<Motorista> motoristas = new Repositorio<>();

    public static void main(String[] args) {
        int opcao;
        do {
            mostrarMenu();
            opcao = entrada.lerInteiro("Escolha: ");

            switch (opcao) {
                case 1 -> cadastrarVeiculo();
                case 2 -> cadastrarMotorista();
                case 3 -> vincular();
                case 4 -> desvincular();
                case 5 -> listarVeiculos();
                case 6 -> listarMotoristas();
                case 7 -> relatorioPorCategoria();
                case 0 -> System.out.println("Até logo!");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("===== CONTROLE DE VEÍCULOS =====");
        System.out.println("1 - Cadastrar veículo");
        System.out.println("2 - Cadastrar motorista");
        System.out.println("3 - Vincular motorista a veículo");
        System.out.println("4 - Desvincular veículo");
        System.out.println("5 - Listar veículos");
        System.out.println("6 - Listar motoristas");
        System.out.println("7 - Relatório de veículos por categoria");
        System.out.println("0 - Sair");
    }

    private static void cadastrarVeiculo() {
        String placa = entrada.lerTexto("Placa: ").toUpperCase();
        String modelo = entrada.lerTexto("Modelo: ");
        CategoriaVeiculo categoria =
                entrada.lerEnum("Categoria do veículo:", CategoriaVeiculo.values());

        if (veiculos.adicionar(new Veiculo(placa, modelo, categoria))) {
            System.out.println("Veículo cadastrado!");
        } else {
            System.out.println("Já existe um veículo com essa placa.");
        }
    }

    private static void cadastrarMotorista() {
        String numeroCnh = entrada.lerTexto("Número da CNH: ");
        String nome = entrada.lerTexto("Nome: ");
        CategoriaCNH categoria =
                entrada.lerEnum("Categoria da CNH:", CategoriaCNH.values());

        if (motoristas.adicionar(new Motorista(numeroCnh, nome, categoria))) {
            System.out.println("Motorista cadastrado!");
        } else {
            System.out.println("Já existe um motorista com essa CNH.");
        }
    }

    private static void vincular() {
        Motorista motorista = motoristas.buscarPorId(entrada.lerTexto("Número da CNH: "));
        if (motorista == null) {
            System.out.println("Motorista não encontrado.");
            return;
        }

        Veiculo veiculo = veiculos.buscarPorId(entrada.lerTexto("Placa: "));
        if (veiculo == null) {
            System.out.println("Veículo não encontrado.");
            return;
        }

        if (motorista.vincular(veiculo)) {
            System.out.println("Vínculo realizado!");
        } else {
            System.out.println("CNH " + motorista.getCategoria().name()
                    + " não permite dirigir " + veiculo.getCategoria() + ".");
        }
    }

    private static void desvincular() {
        Veiculo veiculo = veiculos.buscarPorId(entrada.lerTexto("Placa: "));
        if (veiculo == null) {
            System.out.println("Veículo não encontrado.");
        } else if (veiculo.getMotorista() == null) {
            System.out.println("Esse veículo não tem motorista.");
        } else {
            veiculo.getMotorista().desvincular(veiculo);
            System.out.println("Veículo desvinculado!");
        }
    }

    private static void listarVeiculos() {
        List<Veiculo> lista = veiculos.listarTodos();
        if (lista.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado.");
            return;
        }
        for (Veiculo veiculo : lista) {
            System.out.println(veiculo);
        }
    }

    private static void listarMotoristas() {
        List<Motorista> lista = motoristas.listarTodos();
        if (lista.isEmpty()) {
            System.out.println("Nenhum motorista cadastrado.");
            return;
        }
        for (Motorista motorista : lista) {
            System.out.println(motorista);
            for (Veiculo veiculo : motorista.getVeiculos()) {
                System.out.println("    -> " + veiculo);
            }
        }
    }

    /** Usa um HashMap para agrupar: chave = categoria, valor = lista de veículos. */
    private static void relatorioPorCategoria() {
        Map<CategoriaVeiculo, List<Veiculo>> grupos = new HashMap<>();

        for (Veiculo veiculo : veiculos.listarTodos()) {
            CategoriaVeiculo categoria = veiculo.getCategoria();

            // Primeira vez que a categoria aparece: cria a lista dela
            if (!grupos.containsKey(categoria)) {
                grupos.put(categoria, new ArrayList<>());
            }
            grupos.get(categoria).add(veiculo);
        }

        if (grupos.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado.");
            return;
        }

        // Atenção: o HashMap não garante a ordem das chaves
        for (Map.Entry<CategoriaVeiculo, List<Veiculo>> grupo : grupos.entrySet()) {
            System.out.println(grupo.getKey().name() + ": " + grupo.getValue().size());
            for (Veiculo veiculo : grupo.getValue()) {
                System.out.println("    " + veiculo);
            }
        }
    }
}
