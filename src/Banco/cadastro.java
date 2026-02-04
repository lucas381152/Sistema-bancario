package Banco;



public class cadastro {
    private String nome;
    private String banco;
    private int numero_da_conta;

	
    public cadastro( String nome, String banco, int numero_da_conta) {
        validardados(nome, banco, numero_da_conta);

        this.nome= nome;
        this.banco = banco;
        this.numero_da_conta = numero_da_conta;
    
        
    }
    
    private void validardados( String nome, String banco, int numero_da_conta){
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio"); 
        }
        if (banco == null || banco.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do banco não pode ser vazio"); 
        }
        if (numero_da_conta < 0) {
            throw new IllegalArgumentException("numero da conta não pode ser negativo");
        }
    
        
    }

    /**
     * @return String return the nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * @param nome the nome to set
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * @return String return the banco
     */
    public String getBanco() {
        return banco;
    }

    /**
     * @param banco the banco to set
     */
    public void setBanco(String banco) {
        this.banco = banco;
    }

    /**
     * @return int return the numero_da_conta
     */
    public int getNumero_da_conta() {
        return numero_da_conta;
    }

    /**
     * @param numero_da_conta the numero_da_conta to set
     */
    public void setNumero_da_conta(int numero_da_conta) {
        this.numero_da_conta = numero_da_conta;
    }



}
	
	
		
	
