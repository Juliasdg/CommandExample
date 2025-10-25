package commands;

import domain.Luz;
import interfaces.Command;

/**
 *
 * \comando concreto que liga a luz
 * @author Júlia Dias
 */

// Implementa a interface Command
public class LigarLuzCommand implements Command {
    // Armazena o receptor (Luz)
    private Luz luz;
    
    // Construtor recebe o receptor
    public LigarLuzCommand(Luz luz) {
        // Associa o receptor a este comando
        this.luz = luz;
    }
    
    // Método exigido pela interface Command
    public void execute() {
        // Chama o método do receptor para ligar a luz
        luz.ligar();
    }
}
