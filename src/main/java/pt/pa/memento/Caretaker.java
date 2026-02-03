package pt.pa.memento;

import java.util.Stack;

/**
 * A classe Caretaker gerencia o histórico de estados de uma rota, permitindo salvar e restaurar estados anteriores usando o padrão Memento.
 *
 * A classe armazena um histórico de objetos `RouteMemento` em uma pilha, permitindo a funcionalidade de "desfazer" (undo) para restaurar o estado
 * anterior de uma rota. Esse padrão é útil para implementar funcionalidades como desfazer alterações ou revisitar estados passados.
 *
 * <p>Exemplo de uso:</p>
 * <pre>
 * Caretaker caretaker = new Caretaker();
 * RouteMemento memento = new RouteMemento(stopCodeStart, stopCodeEnd, ...);
 * caretaker.save(memento);  // Salva o estado atual da rota
 * RouteMemento previousState = caretaker.undo();  // Restaura o estado anterior
 * </pre>
 *
 * <p>O Caretaker mantém o estado da rota em uma pilha, onde o último estado salvo é o primeiro a ser restaurado (LIFO - Last In, First Out).</p>
 */
public class Caretaker {
    private final Stack<RouteMemento> history = new Stack<>();
    /**
     * Salva o estado atual da rota no histórico.
     *
     * Este método empurra o objeto Memento passado para a pilha de históricos, permitindo que o estado atual seja restaurado posteriormente.
     *
     * @param memento O Memento que contém o estado da rota a ser salvo.
     */
    public void save(RouteMemento memento) {
        history.push(memento);
    }
    /**
     * Restaura o estado anterior da rota, removendo o último estado salvo.
     *
     * Se houver estados no histórico, este método retorna o último Memento salvo e o remove da pilha. Se não houver estados, retorna null.
     *
     * @return O Memento com o estado anterior da rota ou null se não houver estados no histórico.
     */
    public RouteMemento undo() {
        return history.isEmpty() ? null : history.pop();
    }

    /**
     * Verifica se existem Mementos no histórico.
     *
     * Este método retorna verdadeiro se houver pelo menos um Memento no histórico, permitindo verificar se há estados anteriores
     * para restaurar.
     *
     * @return true se houver Mementos no histórico, false caso contrário.
     */
    public boolean hasMementos() {
        return !history.isEmpty();
    }
}
