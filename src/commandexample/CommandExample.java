package commandexample;

import commands.DesligarLuzCommand;
import commands.LigarLuzCommand;
import domain.ControleRemoto;
import domain.Luz;
import interfaces.Command;

/**
 *
 * @author Júlia Dias
 */
public class CommandExample {
    public static void main(String[] args) {
        Luz luz = new Luz();
        
        //cria o comando de ligar, associado à mesma luz
        Command ligar = new LigarLuzCommand(luz);
        
        //Cria o comando de desligar, associado à mesma luz
        Command desligar = new DesligarLuzCommand(luz);
        
        //Cria o invocador 
        ControleRemoto controle = new ControleRemoto();
        
         // Configura o comando atual do controle para "ligar"
        controle.setCommand(ligar);
        
        // Executa o comando configurado (liga a luz)
        controle.apertarBotao();
        
        // Troca o comando atual para "desligar"
        controle.setCommand(desligar);
        
        // Executa o comando (desliga a luz)
        controle.apertarBotao();
    }
}