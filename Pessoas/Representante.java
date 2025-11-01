package Pessoas;

import java.util.ArrayList;

public class Representante {
    private String nome;
    private String usuario;
    private String senha;
    private ArrayList<String> metas;
    private float comissao;

    
    public Representante(String nome, String usuario, String senha, ArrayList<String> metas, float comissao) {
        this.nome = nome;
        this.usuario = usuario;
        this.senha = senha;
        this.metas = metas;
        this.comissao = comissao;
    }

    public String getNome() {
        return nome;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getSenha() {
        return senha;
    }

    public ArrayList<String> getMetas() {
        return metas;
    }

    public float getComissao() {
        return comissao;
    }
}
