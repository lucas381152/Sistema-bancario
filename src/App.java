import javax.swing.JOptionPane;
import Banco.Conta;

public class App {
    public static void main(String[] args) throws Exception {
        
        Conta cont = null;
        int opc = 0;

        while (opc != 3) {
            // Criando o Menu em uma String para exibir na janelinha
            String menu = "============ BANCO SA ============\n" +
                          "1- ABRIR CONTA\n" +
                          "2- DEPOSITO E SAQUE\n" +
                          "3- SAIR\n" +
                          "==================================\n" +
                          "Escolha uma opcao:";
            
            String entrada = JOptionPane.showInputDialog(null, menu);
            
            // Verifica se o usuário clicou em "Cancelar" ou fechou a janela
            if (entrada == null) break; 

            opc = Integer.parseInt(entrada);

            switch (opc) {
                case 1:
                    String nome = JOptionPane.showInputDialog(null, "CADASTRO DE CLIENTE\nDigite seu nome:");
                    String banco = JOptionPane.showInputDialog(null, "Digite o nome do banco:");
                    int num = Integer.parseInt(JOptionPane.showInputDialog(null, "Numero da conta:"));
                    int saldoInicial = Integer.parseInt(JOptionPane.showInputDialog(null, "Saldo Inicial:"));

                    cont = new Conta(nome, banco, num, saldoInicial);
                    JOptionPane.showMessageDialog(null, "[!] Conta criada com sucesso para: " + cont.getNome());
                    break;

                case 2:
                    if (cont == null) {
                        JOptionPane.showMessageDialog(null, "[ERRO] Crie uma conta primeiro (Opcao 1).", "Erro", JOptionPane.ERROR_MESSAGE);
                    } else {
                        String menuOperacoes = "------- OPERACOES -------\n" +
                                               "1- Deposito\n" +
                                               "2- Saque\n" +
                                               "3- Ver Extrato\n" +
                                               "Escolha:";
                        
                        int acao = Integer.parseInt(JOptionPane.showInputDialog(null, menuOperacoes));

                        if (acao == 1) {
                            int valorDep = Integer.parseInt(JOptionPane.showInputDialog(null, "Valor do deposito:"));
                            cont.depositar(valorDep);
                            JOptionPane.showMessageDialog(null, "Deposito realizado com sucesso!");
                        } 
                        else if (acao == 2) {
                            int valorSaq = Integer.parseInt(JOptionPane.showInputDialog(null, "Valor do saque:"));
                            cont.sacar(valorSaq);
                            JOptionPane.showMessageDialog(null, "Saque processado!");
                        } 
                        else if (acao == 3) {
                            String extrato = "==================================\n" +
                                             "         EXTRATO BANCARIO         \n" +
                                             "==================================\n" +
                                             "Titular: " + cont.getNome() + "\n" +
                                             "Banco:   " + cont.getBanco() + "\n" +
                                             "Conta:   " + cont.getNumero_da_conta() + "\n" +
                                             "----------------------------------\n" +
                                             "SALDO ATUAL: R$ " + cont.getSaldo() + "\n" +
                                             "==================================";
                            
                            JOptionPane.showMessageDialog(null, extrato);
                        }
                    }
                    break;

                case 3:
                    JOptionPane.showMessageDialog(null, "Encerrando sistema... Ate logo!");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opcao invalida!", "Aviso", JOptionPane.WARNING_MESSAGE);
                    break;
            }
        }
    }
}