import java.util.ArrayList;
import java.util.List;

/**
 * "Banco de dados" em memória.
 * Graças aos Generics, a mesma classe serve para veículos e motoristas.
 *
 * @param <T> tipo guardado, que precisa ter um identificador
 */
public class Repositorio<T extends Identificavel> {

    private final List<T> itens = new ArrayList<>();

    /** Retorna false se já existir um item com o mesmo identificador. */
    public boolean adicionar(T item) {
        if (buscarPorId(item.getId()) != null) {
            return false;
        }
        itens.add(item);
        return true;
    }

    /** Retorna o item encontrado ou null. */
    public T buscarPorId(String id) {
        for (T item : itens) {
            if (item.getId().equalsIgnoreCase(id)) {
                return item;
            }
        }
        return null;
    }

    public List<T> listarTodos() {
        // Devolve uma cópia para proteger a lista original
        return new ArrayList<>(itens);
    }
}
