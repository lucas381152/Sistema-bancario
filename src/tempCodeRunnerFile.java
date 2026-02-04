
import java.util.Scanner;

import Banco.Conta;

public class App {
    public static void main(String[] args) throws Exception {
        try (Scanner s = new Scanner(System.in)) {
            Conta cont = null;
            int opc = 0;
        
        
            while (opc != 3) {
        System.out.println("==================================");
        System.out.println("============BANCO SA==============");
        System.out.println( "1- ABRIR CONTA");
        System.out.println( "2- DEPOSITO E SAQUE");
        System.out.println( "3- SAIR");
        System.out.println("==================================");  
        opc =  s.nextInt(); 
        switch (opc) {
                case 1: System.out.println("\n======= CADASTRO DE CLIENTE =======");
                    
                System.out.println("Digite seu nome: ");
                    String nome = s.nextLine();
                    System.out.println("Digite o banco: ");
                    String banco = s.nextLine();
                    System.out.println("Número da conta: ");
                    int num = s.nextInt();
                    System.out.println("Saldo Inicial: ");
                    int saldo = s.nextInt();

                    // Aqui chamamos o construtor da classe Conta que arrumamos antes
                    // Passamos 0 para Deposito e Saque iniciais
                    cont = new Conta(nome, banco, num, saldo, 1, 1); 
                    
                    System.out.println("Conta criada com sucesso para: " + cont.getNome());
                        
                    
                    break;
            
                default:
                    break;
                }
            }
        }
    }
}
