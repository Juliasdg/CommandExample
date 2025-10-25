package interfaces;

/**
 Interface Command - define o contrato para todos os comandos
 * Cada comando concreto deve implementar o método execute()
 * @author Julia Dias
 */
public interface Command {
    // Método que executa a ação encapsulada pelo comando
    public void execute();
}
