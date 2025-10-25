package domain;

import interfaces.Command;

/**
 *
 * Classe que representa o invocador
 * É responsável por chamar o comando configurado
 * @author Júlia Dias
 */
public class ControleRemoto {
    // Armazena o comando atual configurado no controle
    private Command command;
    
    // Define qual comando o controle executará
    public void setCommand(Command command) {
        this.command = command;
    }
    
    // Método que simula apertar o botão do controle
    public void apertarBotao() {
        // Executa o comando atualmente configurado
        this.command.execute();
    }
}
