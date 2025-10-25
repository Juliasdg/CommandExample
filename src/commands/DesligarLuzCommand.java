package commands;

import domain.Luz;
import interfaces.Command;

/**
 *
 * Comando concreto que deliga a luz
 * @author Júlia Dias
 */

//implementa a interface Command
public class DesligarLuzCommand implements Command {
    
    //Referencia ao receptor (a luz)
    private Luz luz;
    
    //Construtor recebe a luz como parametro
    public DesligarLuzCommand(Luz luz) {
        //armazena o receptor para uso posterior
        this.luz = luz;
    }
    
    //Metodo definido pela interface command
    public void execute() {
        //chama o método do receptor para desligar a luz
        luz.desligar();
    }
}
