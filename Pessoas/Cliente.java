package Pessoas;
public class Cliente {
    private String nome;
    private String cpf_cnpj;
    private String endereco;
    private String contato;
    
    public Cliente(String nome, String cpf_cnpj, String endereco, String contato) {
        this.nome = nome;
        this.cpf_cnpj = cpf_cnpj;
        this.endereco = endereco;
        this.contato = contato;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf_cnpj() {
        return cpf_cnpj;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getContato() {
        return contato;
    }

}
